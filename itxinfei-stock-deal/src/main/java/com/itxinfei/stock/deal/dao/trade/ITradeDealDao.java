package com.itxinfei.stock.deal.dao.trade;

import com.itxinfei.stock.entity.trade.TradeDeal;
import org.springframework.stereotype.Repository;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Repository
public interface ITradeDealDao {

    /**
     * 保存成交记录信息
     * @param record
     * @return
     */
    int insert(TradeDeal record);
}
