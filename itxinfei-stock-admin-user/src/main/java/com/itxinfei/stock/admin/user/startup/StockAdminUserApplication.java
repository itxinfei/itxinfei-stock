package com.itxinfei.stock.admin.user.startup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.session.data.redis.config.annotation.web.http.EnableRedisHttpSession;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan(basePackages = {"com.itxinfei"})
@EntityScan(basePackages = {"com.itxinfei"})
@EnableJpaRepositories(basePackages =  {"com.itxinfei"})
@EnableTransactionManagement
@EnableRedisHttpSession
@EnableCaching
@ServletComponentScan(basePackages = {"com.itxinfei"})
public class StockAdminUserApplication {

    public static void main(String[] args) {

        SpringApplication.run(StockAdminUserApplication.class, args);
    }
}
