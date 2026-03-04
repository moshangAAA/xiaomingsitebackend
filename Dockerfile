# Stage 1: Build (Maven with Java 21 for Spring Boot 3.2)
FROM maven:3.9.8-eclipse-temurin-21 AS build
WORKDIR /app

# Cache Maven dependencies (speed up rebuilds)
COPY pom.xml .

# Use a retry loop for go-offline to handle intermittent network failures from Aliyun
RUN mvn dependency:go-offline -B -U || mvn dependency:go-offline -B -U || mvn dependency:go-offline -B -U

# Copy source code
COPY src ./src

# Build JAR (skip tests for CI/CD)
RUN mvn clean package -DskipTests

# Verify JAR exists (fail fast if build fails)
RUN ls -la target/*.jar || (echo "ERROR: No JAR file found in target/ - build failed!" && exit 1)

# Extract layers (Spring Boot 3.x layer tools)
RUN java -Djarmode=layertools -jar target/*.jar extract --destination target/extracted

# Stage 2: Runtime (Lightweight Java 21 JRE)
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Create log directory FIRST (as root, before switching user)
RUN mkdir -p /app/logs

# Create non-root user and set permissions for entire /app directory
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
RUN chown -R appuser:appgroup /app

# Switch to non-root user (security best practice)
USER appuser

# Copy extracted layers from build stage
COPY --from=build /app/target/extracted/dependencies/ ./
COPY --from=build /app/target/extracted/spring-boot-loader/ ./
COPY --from=build /app/target/extracted/snapshot-dependencies/ ./
COPY --from=build /app/target/extracted/application/ ./

# Expose API port
EXPOSE 8080

# Default Spring profile
ENV SPRING_PROFILES_ACTIVE=dev

# UTF-8 encoding + faster startup
ENV LANG=en_US.UTF-8
ENV LC_ALL=en_US.UTF-8
ENV JAVA_OPTS="-Djava.security.egd=file:/dev/./urandom -Dfile.encoding=UTF-8"

# CORRECT Entrypoint for Spring Boot 3.2+
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS org.springframework.boot.loader.launch.JarLauncher"]