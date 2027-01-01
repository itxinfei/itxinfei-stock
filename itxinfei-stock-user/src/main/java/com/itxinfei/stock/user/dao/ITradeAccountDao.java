package com.itxinfei.stock.user.dao;

import com.itxinfei.stock.entity.user.TradeAccount;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Repository
public interface ITradeAccountDao {

    /**
     * 新增交易账号信息
     * @param record
     * @return
     */
    int insert(TradeAccount record);


    /**
     * 根据账号编号获取交易用户对象
     * @param accountNo
     * @return
     */
    TradeAccount getByAccountNo(@Param("accountNo") String accountNo);
}
