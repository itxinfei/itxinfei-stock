package com.itxinfei.stock.proxy.processor;

import com.itxinfei.stock.struct.netty.trade.StockMessage;
import io.netty.channel.ChannelHandlerContext;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
public interface IBaseStockProcessor {

    /**
     * 处理客户端的请求
     * @param channelHandlerContext
     * @param stockMessage
     */
    public void processRequest(ChannelHandlerContext channelHandlerContext, StockMessage stockMessage);

}
