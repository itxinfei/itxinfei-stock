package com.itxinfei.stock.deal.dao.biz;

import com.itxinfei.stock.entity.user.TradeUser;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;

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
     * 根据ID获取用户对象
     * @param id
     * @return
     */
    TradeUser getById(Long id);

    /**
     * 更新用户登陆信息
     * @param id
     * @param lastLoginTime
     * @return
     */
    int updateUserLogin(@Param("id") Long id, @Param("lastLoginTime") Date lastLoginTime);

}
