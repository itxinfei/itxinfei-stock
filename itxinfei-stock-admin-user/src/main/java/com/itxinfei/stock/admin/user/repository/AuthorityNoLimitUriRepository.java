package com.itxinfei.stock.admin.user.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.itxinfei.stock.entity.user.AuthorityNoLimitUri;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Repository
public interface AuthorityNoLimitUriRepository extends CrudRepository<AuthorityNoLimitUri, Long>, PagingAndSortingRepository<AuthorityNoLimitUri, Long>, JpaSpecificationExecutor {

    /**
     * 获取所有的公开菜单数据信息
     * @return
     */
    List<AuthorityNoLimitUri> findAll();

}
