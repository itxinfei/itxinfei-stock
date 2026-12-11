package com.itxinfei.stock.pending.dao.biz;


import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;

import com.itxinfei.stock.common.utils.GlobalConstants;
import com.itxinfei.stock.entity.product.TradeStock;


@Repository
public interface ITradeStockDao {



    @Cacheable(value= GlobalConstants.STOCK_PRODUCT_KEY)
    public TradeStock getById(Long id);

}