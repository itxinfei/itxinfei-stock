package com.itxinfei.stock.admin.user.repository;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.itxinfei.stock.entity.product.QTradeStockCategory;
import com.itxinfei.stock.entity.product.TradeStockCategory;
import com.querydsl.core.types.dsl.StringExpression;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

/**
 * <p>Description: </p>
 * @date  
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * @name   
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@RepositoryRestResource(path = "/authorityTradeStockCat")
public interface TradeStockCategoryRepository extends QuerydslPredicateExecutor<TradeStockCategory>, QuerydslBinderCustomizer<QTradeStockCategory>,
        CrudRepository<TradeStockCategory, Long>, PagingAndSortingRepository<TradeStockCategory, Long>, JpaSpecificationExecutor<TradeStockCategory> {

    @Override
    default public void customize(QuerydslBindings bindings, QTradeStockCategory obj) {

        bindings.bind(obj.name).first(StringExpression::contains); // 模糊查询, 分类名称
        bindings.bind(obj.code).first(StringExpression::contains); // 模糊查询, 分类编号
    }

    @Operation(summary = "根据分类编号获取对象")
    @Parameters({
            @Parameter(description = "分类编号", name = "code", required = true)
    })
    TradeStockCategory findByCode(@Param("code") String code);
}
