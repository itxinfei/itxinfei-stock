package com.itxinfei.bulls.stock.deal.service.trade;

import com.itxinfei.bulls.stock.common.exception.ComponentException;
import com.itxinfei.bulls.stock.entity.quote.TradeStockQuoteLast;
import com.itxinfei.bulls.stock.entity.trade.TradeOrder;
import com.itxinfei.bulls.stock.struct.grpc.trade.PlaceOrderRequest;

/**
 * <p>Description: </p>
 * @date 
 * @author 
 * @version 1.0
 * <p>Copyright:Copyright(c)2020</p>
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
