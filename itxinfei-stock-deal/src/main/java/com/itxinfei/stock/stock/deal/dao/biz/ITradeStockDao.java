package com.itxinfei.stock.stock.deal.dao.biz;


import com.itxinfei.stock.stock.common.utils.GlobalConstants;
import com.itxinfei.stock.stock.entity.product.TradeStock;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;


@Repository
public interface ITradeStockDao {



    @Cacheable(value= GlobalConstants.STOCK_PRODUCT_KEY)
    public TradeStock getById(Long id);

}