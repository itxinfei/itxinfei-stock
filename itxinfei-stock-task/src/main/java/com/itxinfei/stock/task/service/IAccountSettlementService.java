package com.itxinfei.stock.task.service;
/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
public interface IAccountSettlementService {

    /**
     * 生成账户的交割单数据
     * @param param
     */
    void generateAccountSettlement(String param);
}
