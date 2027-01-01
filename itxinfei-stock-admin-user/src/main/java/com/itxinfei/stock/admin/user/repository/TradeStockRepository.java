package com.itxinfei.stock.admin.user.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.itxinfei.stock.entity.product.QTradeStock;
import com.itxinfei.stock.entity.product.TradeStock;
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
@RepositoryRestResource(path = "/authorityTradeStock")
public interface TradeStockRepository extends QuerydslPredicateExecutor<TradeStock>, QuerydslBinderCustomizer<QTradeStock>, CrudRepository<TradeStock, Long>, PagingAndSortingRepository<TradeStock, Long>, JpaSpecificationExecutor<TradeStock> {

    @Override
    default public void customize(QuerydslBindings bindings, QTradeStock obj) {

        bindings.bind(obj.name).first(StringExpression::contains); // 股票名称
        bindings.bind(obj.code).first(StringExpression::contains); // 股票代码
    }

    @Operation(summary = "根据股票编号获取对象")
    @Parameters({
            @Parameter(description = "股票编号", name = "code", required = true)
    })
    TradeStock findByCode(@Param("code") String code);

    @Operation(summary = "根据分类编号获取股票数据")
    @Parameters({
            @Parameter(description = "分类编号", name = "categoryId", required = true)
    })
    List<TradeStock> findByCategoryId(@Param("categoryId") Long categoryId);
}
