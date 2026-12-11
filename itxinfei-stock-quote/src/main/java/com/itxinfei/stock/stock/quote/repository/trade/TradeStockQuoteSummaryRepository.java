package com.itxinfei.stock.stock.quote.repository.trade;

import com.itxinfei.stock.stock.entity.quote.TradeStockQuoteSummary;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

/**
 * <p>Description: 股票报价概要数据接口 </p>
 */
@Repository
public interface TradeStockQuoteSummaryRepository extends CrudRepository<TradeStockQuoteSummary, Long>, PagingAndSortingRepository<TradeStockQuoteSummary, Long>, JpaSpecificationExecutor<TradeStockQuoteSummary> {

}
