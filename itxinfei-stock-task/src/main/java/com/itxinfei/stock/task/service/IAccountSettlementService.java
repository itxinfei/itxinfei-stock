package com.itxinfei.stock.task.service;
/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞）</p>
 */
public interface IAccountSettlementService {

    /**
     * 生成账户的交割单数据
     * @param param
     */
    void generateAccountSettlement(String param);
}
