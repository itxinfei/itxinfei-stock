package com.itxinfei.stock.quote.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.hibernate.autoconfigure.HibernateProperties;
import org.springframework.boot.hibernate.autoconfigure.HibernateSettings;
import org.springframework.boot.jpa.autoconfigure.JpaProperties;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import java.util.Map;

/**
 * <p>Description: </p>
 * @date 
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 * <p>Copyright (c) 2026 itxinfei（心飞为你飞）
 */
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        // repository包名
        basePackages = "com.itxinfei.stock.quote.repository.biz",
        // 实体管理bean名称
        entityManagerFactoryRef = "bizEntityManagerFactory",
        // 事务管理bean名称
        transactionManagerRef = "bizTransactionManager"
)
public class BizSystemDataSourceConfiguration {

    @Autowired
    private HibernateProperties hibernateProperties;

    @Autowired
    private JpaProperties jpaProperties;

    @Autowired
    @Qualifier("bizSystemDataSource")
    private DataSource bizSystemDataSource;

    /**
     * 业务数据源工厂管理器, 扫描实体配置信息
     * @param builder
     * @return
     */
    @Bean(name = "bizEntityManagerFactoryBean")
    public LocalContainerEntityManagerFactoryBean tradeEntityManagerFactoryBean(EntityManagerFactoryBuilder builder) {
        return builder.dataSource(bizSystemDataSource)
                .properties(getVendorProperies(bizSystemDataSource))
                .packages("com.itxinfei.stock.entity.product")
                .persistenceUnit("bizPersistentUnit")
                .build();
    }

    private Map<String, Object> getVendorProperies(DataSource dataSource) {
        Map<String, Object> props = hibernateProperties.determineHibernateProperties(jpaProperties.getProperties(), new HibernateSettings());
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        return props;
    }

    /**
     * EntityManagerFactory类似于Hibernate的SessionFactory,mybatis的SqlSessionFactory
     * 总之,在执行操作之前,我们总要获取一个EntityManager,这就类似于Hibernate的Session,
     * mybatis的sqlSession.
     */
    @Bean(name = "bizEntityManagerFactory")
    public EntityManagerFactory tradeEntityManagerFactory(EntityManagerFactoryBuilder builder) {
        return this.tradeEntityManagerFactoryBean(builder).getObject();
    }

    /**
     * 配置事务管理器
     * @param builder
     * @return
     */
    @Bean(name="bizTransactionManager")
    public PlatformTransactionManager tradeTransactionManger(EntityManagerFactoryBuilder builder) {
        return new JpaTransactionManager(tradeEntityManagerFactory(builder));
    }

}
