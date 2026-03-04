package com.xiaoming.config;

import com.xiaoming.entity.Role;
import com.xiaoming.enums.RoleEnum;
import com.xiaoming.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        log.info("Checking and initializing default database roles...");

        for (RoleEnum roleEnum : RoleEnum.values()) {
            if (roleRepository.findByCode(roleEnum).isEmpty()) {
                Role newRole = Role.builder()
                        .code(roleEnum)
                        .description(roleEnum.getDescription())
                        .build();
                roleRepository.save(newRole);
                log.info("Created default role: {}", newRole);
            }
        }

        log.info("Database role initialization complete.");
    }
}
