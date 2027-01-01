package com.itxinfei.stock.admin.user.repository;

import com.itxinfei.stock.entity.user.AuthorityMenuOperation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

/**
 * <p>Description: </p>
 * @date 2019/7/30
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * @name  Mirson
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@RepositoryRestResource(path = "/authorityMenuOperation")
public interface AuthorityMenuOperationRepository extends CrudRepository<AuthorityMenuOperation, Long>, PagingAndSortingRepository<AuthorityMenuOperation, Long>, JpaSpecificationExecutor<AuthorityMenuOperation> {


    @Operation(summary = "根据角色ID查找对应的菜单操作信息")
    @Parameters({
            @Parameter(description = "角色ID", name = "roleId", required = true)
    })
    @Query("select menuOpt from AuthorityMenuOperation menuOpt, AuthorityRoleOperation roleOpt " +
            " where roleOpt.roleId= ?1 and menuOpt.status = 1 " +
            " and roleOpt.operationId = menuOpt.id ")
    public List<AuthorityMenuOperation> findByRoleId(@Param("roleId")Long roleId);



    @Operation(summary = "根据机构类型查找对应的菜单操作信息")
    @Parameters({
            @Parameter(description = "机构类型", name = "institution", required = true)
    })
    @Query("select menuOpt from AuthorityMenuOperation menuOpt, AuthorityMenu menu " +
            " where menu.institutionTypeId = ?1 " +
            " and menu.id = menuOpt.menuId ")
    public List<AuthorityMenuOperation> findByInstitution(@Param("institution") String institution);


    @Operation(summary = "根据菜单ID获取所有操作信息")
    @Parameters({
            @Parameter(description = "菜单ID", name = "menuId", required = true)
    })
    public List<AuthorityMenuOperation> findByMenuId(@Param("menuId") Long menuId);

}
