package com.itxinfei.stock.deal.dao.trade;

import com.itxinfei.stock.entity.trade.TradeOrder;
import org.springframework.stereotype.Repository;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Repository
public interface ITradeOrderDao {

    /**
     * 新增记录
     * @param record
     * @return
     */
    int insert(TradeOrder record);

    /**
     * 根据ID获取订单
     * @param id
     * @return
     */
    TradeOrder getById(Long id);
}
