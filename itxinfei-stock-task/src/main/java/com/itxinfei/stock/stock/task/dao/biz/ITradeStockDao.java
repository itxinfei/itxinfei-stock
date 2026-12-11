package com.itxinfei.stock.stock.task.dao.biz;


import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;

import com.itxinfei.stock.stock.common.utils.GlobalConstants;
import com.itxinfei.stock.stock.entity.product.TradeStock;


@Repository
public interface ITradeStockDao {



    @Cacheable(value= GlobalConstants.STOCK_PRODUCT_KEY)
    public TradeStock getById(Long id);

    /**
     * 获取所有有效的股票产品数据
     * @return
     */
    public List<TradeStock> getAllValidStocks();

}