package com.itxinfei.stock.task.service;

import org.springframework.transaction.annotation.Transactional;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
public interface IAccountPositionInterestService {
    /**
     * 生成账户的仓位利息
     * @param param
     */
    @Transactional(rollbackFor = Exception.class)
    void generateAccountPositionInterest(String param);
}
