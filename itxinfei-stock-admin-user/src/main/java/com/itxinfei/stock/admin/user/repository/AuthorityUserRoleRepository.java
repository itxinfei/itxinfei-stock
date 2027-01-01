package com.itxinfei.stock.admin.user.repository;

import com.itxinfei.stock.entity.user.AuthorityUserRole;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>Description: </p>
 * @date 2019/7/30
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * @name mirson
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@RepositoryRestResource(path = "/authorityUserRole")
public interface AuthorityUserRoleRepository extends CrudRepository<AuthorityUserRole, Long>, PagingAndSortingRepository<AuthorityUserRole, Long>, JpaSpecificationExecutor<AuthorityUserRole> {

    @Operation(summary = "根据用户ID获取所有已分配的角色")
    @Parameters({
            @Parameter(description = "用户ID", name = "userId", required = true)
    })
    List<AuthorityUserRole> findAllByUserId(@Param("userId") Long userId);


    @Operation(summary = "根据角色ID获取所有用户与角色的关联关系")
    @Parameters({
            @Parameter(description = "角色ID", name = "roleId", required = true)
    })
    List<AuthorityUserRole> findAllByRoleId(@Param("roleId") Long roleId);


    /**
     * 根据角色ID删除用户和角色关联关系
     * @param roleId
     */
    @Transactional
    @Modifying
    @Query(" delete from AuthorityUserRole where roleId = :roleId")
    void deleteAllByRoleId(@Param("roleId") Long roleId);


}
