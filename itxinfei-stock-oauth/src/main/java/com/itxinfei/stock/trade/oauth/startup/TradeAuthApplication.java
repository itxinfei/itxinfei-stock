package com.itxinfei.stock.trade.oauth.startup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * <p>Description: </p>
 * @date 2020/1/2
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan(basePackages = {"com.itxinfei"})
@EntityScan(basePackages = {"com.itxinfei"})
@EnableJpaRepositories(basePackages = {"com.itxinfei"})
@EnableCaching
public class TradeAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(TradeAuthApplication.class, args);
    }
}
