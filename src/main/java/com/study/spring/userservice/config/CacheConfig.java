package com.study.spring.userservice.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

/**
 * packageName    : com.study.spring.userservice.config  <br>
 * fileName       : CacheConfig  <br>
 * author         : Eom SeungHo  <br>
 * date           : 2026-01-21  <br>
 * description    : <br><br> 캐시 등록
 *
 */

@Configuration
@EnableCaching
public class CacheConfig {

    @Bean
    public CacheManager cacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager();
        cacheManager.setCaffeine(
                Caffeine.newBuilder()
                        .maximumSize(10_000)
                        .expireAfterWrite(30, TimeUnit.SECONDS)
        );
        return cacheManager;
    }
}