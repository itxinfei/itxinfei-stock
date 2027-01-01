package com.itxinfei.stock.admin.user.repository;

import com.itxinfei.stock.entity.user.AuthorityRole;
import com.itxinfei.stock.entity.user.QAuthorityRole;
import com.querydsl.core.types.dsl.StringExpression;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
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
 * @date 2019/7/30
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * @name  Mirson
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@RepositoryRestResource(path = "/authorityRole")
public interface AuthorityRoleRepository extends QuerydslPredicateExecutor<AuthorityRole>, QuerydslBinderCustomizer<QAuthorityRole>, CrudRepository<AuthorityRole, Long>, PagingAndSortingRepository<AuthorityRole, Long>, JpaSpecificationExecutor<AuthorityRole> {

    @Override
    default public void customize(QuerydslBindings bindings, QAuthorityRole obj) {

        bindings.bind(obj.roleName).first(StringExpression::contains); // 模糊查询
    }


    @Operation(summary = "根据角色名称获取数据")
    @Parameters({
            @Parameter(description = "角色名称", name = "roleName", required = true)
    })
    List<AuthorityRole> findByRoleName(@Param("roleName") String roleName, Pageable pageable);

    @Operation(summary = "根据机构ID获取所有角色")
    @Parameters({
            @Parameter(description = "机构ID", name = "institutionId", required = true)
    })
    List<AuthorityRole> findByInstitutionId(@Param("institutionId") Long institutionId);

}
