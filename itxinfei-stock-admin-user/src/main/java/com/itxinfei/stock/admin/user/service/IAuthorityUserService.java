package com.itxinfei.stock.admin.user.service;

import com.itxinfei.stock.common.exception.ComponentException;
import com.itxinfei.stock.entity.user.AuthorityUser;

/**
 * <p>Description: </p>
 * @date  
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * @name   
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
public interface IAuthorityUserService {
    /**
     * 新增用户接口
     * @param user
     * @param loginUser
     * @throws ComponentException
     */
    void addUser(AuthorityUser user, AuthorityUser loginUser) throws ComponentException;

    /**
     * 用户登陆接口处理逻辑
     * @param username
     * @param password
     * @param clientIp
     * @throws ComponentException
     */
    AuthorityUser userLogin(String userAccount, String password, String clientIp) throws ComponentException;

    /**
     * 重置用户密码接口, 新密码为"账号+123"
     * @param newPwd
     * @param userAccount
     * @param loginUser
     * @throws ComponentException
     */
    void resetPwd(String userAccount, AuthorityUser loginUser) throws ComponentException;
}
