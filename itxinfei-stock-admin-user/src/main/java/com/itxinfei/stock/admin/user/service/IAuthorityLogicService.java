package com.itxinfei.stock.admin.user.service;

import com.itxinfei.stock.common.exception.BusinessException;
import com.itxinfei.stock.common.exception.ComponentException;
import com.itxinfei.stock.entity.user.AuthorityUser;
import com.itxinfei.stock.entity.user.AuthorityUserRole;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
public interface IAuthorityLogicService {
    /**
     * 保存角色指定的权限信息(支持批量方式, 多个角色可以同时保存)
     * @param roleAuth
     * @param roleIds
     * @throws BusinessException
     */
    @Transactional(rollbackFor = Exception.class)
    void saveProvileges(String roleAuth, String... roleIds) throws BusinessException;

    /**
     * 分配用户与角色的关联关系接口
     * @param authorityUserRole
     * @param authorityUser
     * @throws ComponentException
     */
    void userAssignRoles(AuthorityUserRole authorityUserRole, AuthorityUser authorityUser) throws ComponentException;
}
