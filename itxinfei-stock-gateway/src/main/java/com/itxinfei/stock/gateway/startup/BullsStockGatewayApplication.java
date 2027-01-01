package com.itxinfei.stock.gateway.startup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

/**
 * <p>Description: </p>
 * @date 2019/12/12
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * @name  Mirson
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan(basePackages = {"com.itxinfei"})
public class BullsStockGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(BullsStockGatewayApplication.class, args);
    }
}
