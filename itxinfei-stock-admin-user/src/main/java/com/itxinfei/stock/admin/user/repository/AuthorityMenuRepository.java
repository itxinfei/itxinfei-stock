package com.itxinfei.stock.admin.user.repository;

import com.itxinfei.stock.entity.user.AuthorityMenu;
import com.itxinfei.stock.entity.user.QAuthorityMenu;
import com.querydsl.core.types.dsl.StringExpression;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

/**
 * <p>Description: </p>
 * @date 2019/7/29
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@RepositoryRestResource(path = "/authorityMenu")
public interface AuthorityMenuRepository extends QuerydslPredicateExecutor<AuthorityMenu>, QuerydslBinderCustomizer<QAuthorityMenu>,
        CrudRepository<AuthorityMenu, Long>, PagingAndSortingRepository<AuthorityMenu, Long>, JpaSpecificationExecutor<AuthorityMenu> {

    @Override
    default public void customize(QuerydslBindings bindings, QAuthorityMenu menu) {

        bindings.bind(menu.menuName).first(StringExpression::contains); // 模糊查询
        bindings.bind(menu.menuCode).first(StringExpression::equalsIgnoreCase); // 忽略大小写
    }

    /**
     * 根据机构预置类型获取所有菜单
     * @param institutionTypeId
     * @return
     */
    @Operation(summary = "根据机构预置类型获取所有菜单")
    @Parameters({
            @Parameter(description = "机构预置类型编号", name = "institutionTypeId", required = true)
    })
    List<AuthorityMenu> findByInstitutionTypeId(@Param("institutionTypeId") String institutionTypeId);


    @Operation(summary = "根据角色ID查找对应的菜单信息")
    @Parameters({
            @Parameter(description = "角色ID", name = "roleId", required = true)
    })
    @Query("select menu from AuthorityMenu menu, AuthorityRoleMenu roleMenu " +
            " where roleMenu.roleId = ?1 and menu.status = 1 " +
            " and roleMenu.menuId = menu.id ")
    public List<AuthorityMenu> findByRoleId(@Param("roleId")Long roleId);


}
