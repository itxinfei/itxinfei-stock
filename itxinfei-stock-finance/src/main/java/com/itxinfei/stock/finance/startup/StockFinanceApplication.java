package com.itxinfei.stock.finance.startup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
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
@EnableTransactionManagement
@ComponentScan(basePackages = {"com.itxinfei"})
public class StockFinanceApplication {

    public static void main(String[] args) {
        SpringApplication.run(StockFinanceApplication.class, args);
    }
}
