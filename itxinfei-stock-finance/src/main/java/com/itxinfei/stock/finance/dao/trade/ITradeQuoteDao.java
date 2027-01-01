package com.itxinfei.stock.finance.dao.trade;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * <p>Description: </p>
 * @date 2019/8/21
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * @name  Mirson
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Repository
public interface ITradeQuoteDao {

    // 获取昨日收盘价格
    Long getLastPrice(@Param("stockId") Long stockId, @Param("beginTime") Long beginTime, @Param("endTime") Long endTime);
}
