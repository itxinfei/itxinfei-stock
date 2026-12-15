package com.itxinfei.stock.quote.config.sharding;

import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;

import java.util.Collection;

/**
 * <p>Description: 分库配置规则（当前固定路由到 ds_0）</p>
 * <p>ShardingSphere 5.5.3 接口迁移：{@code PreciseShardingAlgorithm} → {@code StandardShardingAlgorithm}。</p>
 * @version 2.0
 */
public class DataSourceAlg implements StandardShardingAlgorithm<String> {

    /** SPI 类型名，供配置引用 */
    public static final String ALGORITHM_TYPE = "STOCK_DATABASE";

    @Override
    public String doSharding(Collection<String> availableTargetNames, PreciseShardingValue<String> preciseShardingValue) {
        return "ds_0";
    }

    @Override
    public Collection<String> doSharding(Collection<String> availableTargetNames, RangeShardingValue<String> rangeShardingValue) {
        return availableTargetNames;
    }

    @Override
    public String getType() {
        return ALGORITHM_TYPE;
    }
}
