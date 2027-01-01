package com.itxinfei.stock.common.system.service;

import com.itxinfei.stock.entity.system.TradeGlobalConfig;

/**
 * <p>Description: </p>
 * @date 2020/1/7
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
public interface ITradeGlobalConfigService {

    /**
     * 根据编号获取全局系统配置信息
     * @param code
     * @return
     */
    TradeGlobalConfig getTradeGlobalConfigByCode(String code);

    /**
     * 获取指定序列增长ID
     * @param code
     * @return
     */
    Long getNextSeqId(String code);
}
