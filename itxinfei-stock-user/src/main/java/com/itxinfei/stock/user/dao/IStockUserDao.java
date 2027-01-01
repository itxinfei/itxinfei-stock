package com.itxinfei.stock.user.dao;

import com.itxinfei.stock.entity.user.TradeUser;
import com.itxinfei.stock.user.vo.CompanyVo;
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
public interface IStockUserDao {

    /**
     * 根据用户编号获取用户对象信息
     * @param userNo
     * @return
     */
    TradeUser getByUserNo(String userNo);

    /**
     * 校验用户是否已经注册（包括手机号， 邮箱， 用户编号）
     * @param accountNo
     * @return
     */
    Integer checkRegister(@Param("userNo") String userNo, @Param("email") String email, @Param("phone")String phone);

    /**
     * 根据公司ID获取公司对象信息
     * @param id
     * @return
     */
    CompanyVo getCompanyVoById(@Param("id")Long id);


    /**
     * 新增用户信息
     * @param tradeUser
     * @return
     */
    int insert(TradeUser tradeUser);

}
