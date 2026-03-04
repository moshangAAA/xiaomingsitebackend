package com.xiaoming.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RedisConfig {

    @Value("${spring.redis.host}")
    private String host;

    @Value("${spring.redis.port}")
    private String port;

    @Value("${spring.redis.password:}")
    private String password;

    @Bean(destroyMethod = "shutdown")
    public RedissonClient redisson() {
        Config config = new Config();
        String redisUrl = String.format("redis://%s:%s", host, port);

        config.useSingleServer()
                .setAddress(redisUrl)
                .setPassword(password != null && !password.isEmpty() ? password : null);

        return Redisson.create(config);
    }
}
