package com.itxinfei.stock.position.service;

import com.itxinfei.stock.entity.trade.TradePosition;

import java.util.List;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
public interface IStockPositionService {
    /**
     * 获取用户的所有持仓数据
     * @param accountId
     * @return
     */
    List<TradePosition> getAllPositions(Long accountId);
}
