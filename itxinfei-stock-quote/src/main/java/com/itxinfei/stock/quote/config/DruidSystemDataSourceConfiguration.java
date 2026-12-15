package com.itxinfei.stock.quote.config;

import com.alibaba.druid.pool.DruidDataSource;
import com.itxinfei.stock.quote.config.sharding.DataSourceTableAlg;
import org.apache.shardingsphere.driver.api.ShardingSphereDataSourceFactory;
import org.apache.shardingsphere.infra.algorithm.core.config.AlgorithmConfiguration;
import org.apache.shardingsphere.infra.config.rule.RuleConfiguration;
import org.apache.shardingsphere.sharding.api.config.ShardingRuleConfiguration;
import org.apache.shardingsphere.sharding.api.config.rule.ShardingTableRuleConfiguration;
import org.apache.shardingsphere.sharding.api.config.strategy.sharding.StandardShardingStrategyConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

/**
 * <p>Description: 业务库与交易库数据源；交易库经 ShardingSphere 5.5.3 分表</p>
 * <p>迁移说明：3.x 的 {@code ShardingDataSourceFactory.createDataSource(map, rule, map, props)}
 * 在 5.x 改为 {@code ShardingSphereDataSourceFactory.createDataSource(map, rules, props)}，
 * 分表算法由 {@code setTableShardingStrategyConfig(算法实例)} 改为「列 + 算法名」引用，
 * 算法实例通过 {@code shardingAlgorithms} 注册。</p>
 * @version 2.0
 */
@Configuration
public class DruidSystemDataSourceConfiguration {

    private static final String KLINE_LOGIC_TABLE = "t_trade_stock_kline";
    /** ds_0 下三张物理表对应 1 分钟 / 5 分钟 / 30 分钟周期 */
    private static final String KLINE_ACTUAL_NODES =
            "ds_0.t_trade_stock_kline_1,ds_0.t_trade_stock_kline_5,ds_0.t_trade_stock_kline_30";
    /** 算法在集群内的注册名，被分表策略引用 */
    private static final String KLINE_ALGORITHM_NAME = "klinePeriodAlg";
    /** 周期字段 */
    private static final String KLINE_SHARDING_COLUMN = "dataType";

    /***
     * 业务数据源
     * @return
     */
    @Bean(name = "bizSystemDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.bizsystem")
    public DataSource bizSystemDataSource() {
        return new DruidDataSource();
    }

    /**
     * 交易数据源
     * @return
     */
    @Bean(name = "tradeDruidDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.tradesystem")
    public DruidDataSource tradeDruidDataSource() {
        return new DruidDataSource();
    }

    /**
     * 交易数据源 Sharding JDBC 配置
     * @param tradeDruidDataSource 交易库物理数据源
     * @return 经分表代理的数据源
     * @throws Exception 分表数据源构建失败
     */
    @Bean(name = "tradeSystemDataSource")
    @Primary
    public DataSource tradeSystemDataSource(@Autowired DruidDataSource tradeDruidDataSource) throws Exception {
        // 分表规则：逻辑表 → 三张物理表，按 dataType 路由
        ShardingTableRuleConfiguration tableRule =
                new ShardingTableRuleConfiguration(KLINE_LOGIC_TABLE, KLINE_ACTUAL_NODES);
        tableRule.setTableShardingStrategy(
                new StandardShardingStrategyConfiguration(KLINE_SHARDING_COLUMN, KLINE_ALGORITHM_NAME));

        ShardingRuleConfiguration shardingRule = new ShardingRuleConfiguration();
        shardingRule.getTables().add(tableRule);
        // 算法实例注册：type 与实现类 getType() 保持一致，由 SPI 解析
        shardingRule.getShardingAlgorithms().put(
                KLINE_ALGORITHM_NAME,
                new AlgorithmConfiguration(DataSourceTableAlg.ALGORITHM_TYPE, new Properties()));

        Map<String, DataSource> dataSourceMap = new LinkedHashMap<>();
        dataSourceMap.put("ds_0", tradeDruidDataSource);

        Properties properties = new Properties();
        // 5.x 属性名由 sql.show 改为 sql-show
        properties.put("sql-show", true);

        return ShardingSphereDataSourceFactory.createDataSource(
                dataSourceMap, Collections.<RuleConfiguration>singletonList(shardingRule), properties);
    }
}
