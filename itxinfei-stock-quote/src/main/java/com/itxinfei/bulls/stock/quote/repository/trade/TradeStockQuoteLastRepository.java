package com.itxinfei.bulls.stock.quote.repository.trade;

import com.itxinfei.bulls.stock.entity.quote.TradeStockQuoteLast;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

/**
 * <p>Description: 股票分时行情报价数据接口 </p>
 */
@Repository
public interface TradeStockQuoteLastRepository  extends CrudRepository<TradeStockQuoteLast, Long>, PagingAndSortingRepository<TradeStockQuoteLast, Long>, JpaSpecificationExecutor<TradeStockQuoteLast> {

    /**
     * 根据股票ID和时间戳获取对象
     * @param stockId
     * @param time
     * @return
     */
    TradeStockQuoteLast getDistinctByStockIdAndTime(@Param("stockId") Long stockId, @Param("time") Long time);
}
