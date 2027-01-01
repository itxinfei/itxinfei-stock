package com.itxinfei.stock.trade.oauth.repository;

import com.itxinfei.stock.entity.user.TradeUser;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

/**
 * <p>Description: </p>
 *
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 * @date 2020/1/2
 */
@Repository("tradeUserRepository")
public interface TradeUserRepository extends CrudRepository<TradeUser, Long>, PagingAndSortingRepository<TradeUser, Long>, JpaSpecificationExecutor<TradeUser> {

    /**
     * 根据用户账号获取用户对象
     *
     * @param userNo
     * @return
     */
    public TradeUser findByUserNo(String userNo);


}
