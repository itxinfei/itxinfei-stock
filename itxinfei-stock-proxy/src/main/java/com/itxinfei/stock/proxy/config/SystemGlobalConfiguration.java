package com.itxinfei.stock.proxy.config;

import com.itxinfei.stock.common.service.lock.RedisLockService;
import com.itxinfei.stock.common.utils.GlobalConstants;
import org.springframework.boot.jdbc.autoconfigure.health.DataSourceHealthContributorAutoConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.integration.redis.util.RedisLockRegistry;

/**
 * <p>Description: </p>
 * @date 2019/9/24
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * @name  Mirson
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Configuration
@EnableAutoConfiguration(exclude = {DataSourceAutoConfiguration.class,
        DataSourceHealthContributorAutoConfiguration.class, HibernateJpaAutoConfiguration.class})
public class SystemGlobalConfiguration {

    /**
     * 分布式锁配置
     * @param redisConnectionFactory
     * @return
     */
    @Bean
    public RedisLockRegistry redisLockRegistry(RedisConnectionFactory redisConnectionFactory) {
        // 初始化分布式锁管理器， 并设置超时时间
        RedisLockRegistry redisLockRegistry = new RedisLockRegistry(redisConnectionFactory,
                GlobalConstants.DISTRIB_LOCK_FOR_PROXY, GlobalConstants.DISTRIB_LOCK_KEY_EXPIRE);
        return redisLockRegistry;
    }

    /**
     * 分布式处理锁封装类
     * @param redisLockRegistry
     * @return
     */
    @Bean
    public RedisLockService redisLockService(RedisLockRegistry redisLockRegistry) {
        RedisLockService redisLockService = new RedisLockService(redisLockRegistry, GlobalConstants.DISTRIB_LOCK_KEY_WAITTIME);
        return redisLockService;
    }
}
