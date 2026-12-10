package com.itxinfei.trade.bulls.stock.user.config;

import com.itxinfei.bulls.stock.common.generator.GlobalIDGenerator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * <p>Description: </p>
 * @date 
 * @author 
 * @version 1.0
 * <p>Copyright:Copyright(c)2020</p>
 */
@Configuration
public class GlobalSystemConfiguration {

    /**
     *  snowflake的工作中心ID
     */
    @Value("${snowflake.workerId}")
    private Long workerId;

    /**
     * snowflake的数据中心ID
     */
    @Value("${snowflake.datacenterId}")
    private Long datacenterId;

    /**
     * 定义全局ID生成器
     * @return
     */
    @Bean
    public GlobalIDGenerator globalIDGenerator() {
        if(null == workerId || null == datacenterId) {
            return new GlobalIDGenerator();
        }
        return new GlobalIDGenerator(workerId, datacenterId);
    }

}
