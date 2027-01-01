/*
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://github.com/itxinfei/itxinfei-stock
 * 描述：行情推送生产者，使用 StreamBridge 替代已移除的注解式 @Output 绑定
 */
package com.itxinfei.stock.quote.mq;

import org.apache.rocketmq.common.message.MessageConst;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeTypeUtils;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Service
public class QuoteSender {

    /**
     * 绑定名，对应配置 spring.cloud.stream.bindings.quote-out-0
     */
    private static final String OUTPUT_BINDING = "quote-out-0";

    @Autowired
    private StreamBridge streamBridge;

    /**
     * 发送对象消息, 附带TAG标记信息
     * @param msg
     * @param tag
     * @param <T>
     * @throws Exception
     */
    public <T> void sendObject(T msg, String tag) throws Exception {
        Message message = MessageBuilder.withPayload(msg)
                .setHeader(MessageConst.PROPERTY_TAGS, tag)
                .setHeader(MessageHeaders.CONTENT_TYPE, MimeTypeUtils.APPLICATION_JSON)
                .build();
        streamBridge.send(OUTPUT_BINDING, message);
    }

    /**
     * 直接发送对象消息
     * @param msg
     * @param <T>
     * @throws Exception
     */
    public <T> void sendObject(T msg) throws Exception {
        Message message = MessageBuilder.withPayload(msg)
                .setHeader(MessageHeaders.CONTENT_TYPE, MimeTypeUtils.APPLICATION_JSON)
                .build();
        streamBridge.send(OUTPUT_BINDING, message);
    }
}