package com.itxinfei.stock.deal.service.trade;

import com.itxinfei.stock.common.exception.ComponentException;
import com.itxinfei.stock.entity.quote.TradeStockQuoteLast;
import com.itxinfei.stock.entity.trade.TradeOrder;
import com.itxinfei.stock.struct.grpc.trade.PlaceOrderRequest;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
public interface IStockDealService {

    /**
     * 处理市价单接口
     * @param request
     * @param quoteLast
     * @return
     * @throws ComponentException
     */
    TradeOrder processMarketOrder(PlaceOrderRequest request, TradeStockQuoteLast quoteLast) throws ComponentException;

    /**
     * <pre>
     * 获取订单详情接口
     * </pre>
     */
    public TradeOrder getOrder(Long orderId);
}
