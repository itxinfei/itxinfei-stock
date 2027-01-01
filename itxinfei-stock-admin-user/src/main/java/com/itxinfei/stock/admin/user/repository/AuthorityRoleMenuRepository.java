package com.itxinfei.stock.admin.user.repository;

import com.itxinfei.stock.entity.user.AuthorityRoleMenu;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>Description: </p>
 * @date 2019/7/30
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * @name  Mirson
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Repository
public interface AuthorityRoleMenuRepository extends CrudRepository<AuthorityRoleMenu, Long>, PagingAndSortingRepository<AuthorityRoleMenu, Long>, JpaSpecificationExecutor<AuthorityRoleMenu> {


    /**
     * 根据角色ID删除所有角色菜单对象
     * @param roleId
     * @return
     */
    @Transactional
    @Modifying
    @Query(" delete from AuthorityRoleMenu where roleId = :roleId")
    public int deleteAllByRoleId(@Param("roleId") Long roleId);


    /**
     * 根据角色ID获取所有数据
     * @param roleId
     * @return
     */
    public List<AuthorityRoleMenu> findAllByRoleId(@Param("roleId") Long roleId);

}
