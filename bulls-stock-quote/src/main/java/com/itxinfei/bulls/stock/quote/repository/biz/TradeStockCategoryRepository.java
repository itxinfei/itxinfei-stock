package com.itxinfei.bulls.stock.quote.repository.biz;

import com.itxinfei.bulls.stock.entity.product.TradeStockCategory;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

/**
 * <p>Description: 产品分类管理数据层接口  </p>
 */
@Repository
public interface TradeStockCategoryRepository extends CrudRepository<TradeStockCategory, Long>, PagingAndSortingRepository<TradeStockCategory, Long>, JpaSpecificationExecutor<TradeStockCategory> {

    TradeStockCategory findByCode(@Param("code") String code);
}
