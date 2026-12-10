package com.itxinfei.bulls.stock.quote.repository.trade;

import com.itxinfei.bulls.stock.entity.quote.TradeStockQuoteSummary;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * <p>Description: 股票报价概要数据接口 </p>
 */
@Repository
public interface TradeStockQuoteSummaryRepository extends PagingAndSortingRepository<TradeStockQuoteSummary, Long>, JpaSpecificationExecutor<TradeStockQuoteSummary> {

}
