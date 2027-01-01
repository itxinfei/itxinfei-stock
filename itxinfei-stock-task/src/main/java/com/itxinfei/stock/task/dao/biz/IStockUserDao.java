package com.itxinfei.stock.task.dao.biz;

import org.springframework.stereotype.Repository;

import com.itxinfei.stock.entity.user.TradeUser;


/**
 * <p>Description: </p>
 * @date 2019/7/21
 * @author itxinfei（心飞为你飞）
 * @version 1.0

 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Repository
public interface IStockUserDao {


    /**
     * 根据用户账号获取用户对象
     * @param userNo
     * @return
     */
    TradeUser getByUserNo(String userNo);


    /**
     * 根据账号获取用户对象(会检查手机号/邮箱/账号)
     * @param account
     * @return
     */
    TradeUser getByAccount(String account);

}
