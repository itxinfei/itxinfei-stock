/*
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://github.com/itxinfei/itxinfei-stock
 * 描述：行情消息消费绑定，Spring Cloud Stream 4 函数式写法，函数名 quote 对应 quote-in-0
 */
package com.itxinfei.stock.proxy.config;

import com.itxinfei.stock.entity.quote.TradeStockQuoteLast;
import com.itxinfei.stock.proxy.mq.ProxyQuoteConsumer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

/**
 * <p>Description: 行情消息消费绑定配置</p>
 *
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 */
@Configuration
public class QuoteConsumerConfiguration {

    /**
     * 函数式消费者，函数名必须与 spring.cloud.function.definition 一致
     *
     * @param proxyQuoteConsumer 业务处理类
     * @return 消费者
     */
    @Bean
    public Consumer<TradeStockQuoteLast> quote(ProxyQuoteConsumer proxyQuoteConsumer) {
        return proxyQuoteConsumer::receiveInput;
    }
}