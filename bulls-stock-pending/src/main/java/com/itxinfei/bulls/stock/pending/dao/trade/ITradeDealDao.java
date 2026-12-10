package com.itxinfei.bulls.stock.pending.dao.trade;

import org.springframework.stereotype.Repository;

import com.itxinfei.bulls.stock.entity.trade.TradeDeal;


@Repository
public interface ITradeDealDao {

    /**
     * 创建订单数据, 生成订单信息
     * @param record
     * @return
     */
    int insert(TradeDeal record);
}