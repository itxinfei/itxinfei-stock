package com.itxinfei.stock.quote.config.sharding;

import com.itxinfei.stock.common.utils.GlobalConstants;
import lombok.extern.log4j.Log4j2;
import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;

import java.util.Collection;
import java.util.Properties;

/**
 * <p>Description: 分表配置规则（K 线周期映射到独立物理表）</p>
 * <p>ShardingSphere 5.5.3：{@code PreciseShardingAlgorithm} 已移除，改实现 {@code StandardShardingAlgorithm}。</p>
 * @version 2.0
 */
@Log4j2
public class DataSourceTableAlg implements StandardShardingAlgorithm<Integer> {

    /** SPI 类型名，与 ShardingRuleConfiguration 里 AlgorithmConfiguration 的 type 一致 */
    public static final String ALGORITHM_TYPE = "KLINE_PERIOD";

    @Override
    public String doSharding(Collection<String> availableTargetNames, PreciseShardingValue<Integer> preciseShardingValue) {
        log.info("Process in DataSourceTableAlg.doSharding method, targets: " + availableTargetNames
                + ", preciseShardingValue: " + preciseShardingValue);
        String tableName = preciseShardingValue.getLogicTableName() + "_";
        try {
            // 分表规则配置，根据周期类型映射不同的表（周期类型：1 分钟、5 分钟和 30 分钟）
            Integer type = preciseShardingValue.getValue();
            if (type == null) {
                throw new IllegalArgumentException("K-line period is null");
            }
            int period = type;
            if (period == GlobalConstants.KLINE_PERIOD_60) {
                tableName = tableName + "1";
            } else if (period == GlobalConstants.KLINE_PERIOD_300) {
                tableName = tableName + "5";
            } else if (period == GlobalConstants.KLINE_PERIOD_1800) {
                tableName = tableName + "30";
            } else {
                throw new IllegalArgumentException("Not Match Table Rule, type: " + type);
            }
            if (!availableTargetNames.contains(tableName)) {
                throw new IllegalArgumentException("Table not in actual data nodes: " + tableName
                        + ", available: " + availableTargetNames);
            }
            log.info("assign tableName: " + tableName);
            return tableName;
        } catch (RuntimeException e) {
            log.error(e.getMessage(), e);
            throw e;
        }
    }

    /** 范围查询不裁剪，交给全部物理表 */
    @Override
    public Collection<String> doSharding(Collection<String> availableTargetNames, RangeShardingValue<Integer> rangeShardingValue) {
        return availableTargetNames;
    }

    @Override
    public String getType() {
        return ALGORITHM_TYPE;
    }
}
