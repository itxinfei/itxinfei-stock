package com.itxinfei.stock.deal.dao.trade;

import com.itxinfei.stock.entity.trade.TradeDeal;
import org.springframework.stereotype.Repository;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞）</p>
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
