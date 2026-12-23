package com.itxinfei.stock.position.service;

import com.itxinfei.stock.entity.trade.TradePosition;

import java.util.List;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞）</p>
 */
public interface IStockPositionService {
    /**
     * 获取用户的所有持仓数据
     * @param accountId
     * @return
     */
    List<TradePosition> getAllPositions(Long accountId);
}
