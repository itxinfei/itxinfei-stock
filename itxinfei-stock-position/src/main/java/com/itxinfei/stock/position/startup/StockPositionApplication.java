package com.itxinfei.stock.position.startup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞）</p>
 */
@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan(basePackages = {"com.itxinfei"})
public class StockPositionApplication {

    public static void main(String[] args) {
        SpringApplication.run(StockPositionApplication.class, args);
    }
}
