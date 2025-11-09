package com.rbac.config;

import com.rbac.dao.DaoFactory;
import com.rbac.dao.factory.MySqlDaoFactory;
import com.rbac.dao.factory.PostgreSqlDaoFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * DAO工厂配置类
 * 负责根据配置文件动态选择数据库类型，并提供对应的DAO工厂实例
 */
@Configuration
public class FactoryConfig {
    
    @Value("${database.type:mysql}")
    private String databaseType;
    
    /**
     * 根据配置文件中的数据库类型，提供对应的DAO工厂实例
     * @param mySqlDaoFactory MySQL DAO工厂
     * @param postgreSqlDaoFactory PostgreSQL DAO工厂
     * @return DAO工厂实例
     */
    @Bean
    public DaoFactory daoFactory(MySqlDaoFactory mySqlDaoFactory, PostgreSqlDaoFactory postgreSqlDaoFactory) {
        if ("postgresql".equalsIgnoreCase(databaseType)) {
            return postgreSqlDaoFactory;
        } else {
            // 默认使用MySQL
            return mySqlDaoFactory;
        }
    }
}