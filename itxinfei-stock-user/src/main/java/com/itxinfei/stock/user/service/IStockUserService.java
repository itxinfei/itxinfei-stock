package com.itxinfei.stock.user.service;

import com.itxinfei.stock.common.exception.BusinessException;
import com.itxinfei.stock.common.exception.ComponentException;
import com.itxinfei.stock.entity.user.TradeUser;
import com.itxinfei.stock.common.web.vo.user.TradeUserVo;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
public interface IStockUserService {


    /**
     * 用户登陆
     * @param userNo
     * @param userPwd
     * @return
     */
    TradeUser userLogin(String userNo, String userPwd) throws ComponentException;

    /**
     *  用户注册功能业务接口
     * @param tradeUserVo
     * @return
     * @throws BusinessException
     * @throws ComponentException
     */
    TradeUser userRegister(TradeUserVo tradeUserVo) throws BusinessException, ComponentException;
}
