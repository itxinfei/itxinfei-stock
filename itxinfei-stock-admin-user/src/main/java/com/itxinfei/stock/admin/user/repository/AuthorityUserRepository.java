package com.itxinfei.stock.admin.user.repository;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.transaction.annotation.Transactional;

import com.itxinfei.stock.entity.user.AuthorityUser;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@RepositoryRestResource(path = "/authorityUser")
public interface AuthorityUserRepository extends CrudRepository<AuthorityUser, Long>, PagingAndSortingRepository<AuthorityUser, Long>, JpaSpecificationExecutor {

    /**
     * 根据账号修改用户密码
     * @param account
     * @param password
     * @return
     */
    @Transactional
    @Modifying
    @Query("update AuthorityUser usr set usr.userPassword = :password where usr.userAccount = :account")
    int updateUserPwdByAccount(@Param("account")String account, @Param("password") String password);
}
