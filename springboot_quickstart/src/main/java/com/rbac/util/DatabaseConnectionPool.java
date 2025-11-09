package com.rbac.util;

import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.DataSource;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

/**
 * 数据库连接池单例类
 * 采用双重检查锁定模式实现线程安全的单例
 */
public class DatabaseConnectionPool {
    // 使用volatile关键字确保多线程环境下的可见性和防止指令重排序
    private static volatile DatabaseConnectionPool instance;
    private final DataSource dataSource;
    
    // 私有构造函数，防止外部实例化
    private DatabaseConnectionPool() {
        // 初始化连接池配置
        HikariConfig config = new HikariConfig();
        
        // 从application.yml中提取的配置信息
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");
        config.setJdbcUrl("jdbc:mysql://localhost:3306/rbac_system_strict");
        config.setUsername("root");
        config.setPassword("123456");
        
        // 连接池配置参数
        config.setMaximumPoolSize(10); // 最大连接数
        config.setMinimumIdle(5);      // 最小空闲连接数
        config.setConnectionTimeout(30000); // 获取连接超时时间(毫秒)
        config.setIdleTimeout(600000);      // 连接空闲超时时间(毫秒)
        config.setMaxLifetime(1800000);     // 连接最大生命周期(毫秒)
        
        // 连接泄露防护配置
        config.setLeakDetectionThreshold(60000); // 连接泄露检测阈值(毫秒)
        
        // 初始化数据源
        dataSource = new HikariDataSource(config);
    }
    
    /**
     * 获取数据库连接池单例实例
     * 采用双重检查锁定模式实现线程安全的懒加载
     */
    public static DatabaseConnectionPool getInstance() {
        // 第一次检查，避免不必要的同步
        if (instance == null) {
            // 同步锁，确保线程安全
            synchronized (DatabaseConnectionPool.class) {
                // 第二次检查，避免多线程条件下创建多个实例
                if (instance == null) {
                    instance = new DatabaseConnectionPool();
                }
            }
        }
        return instance;
    }
    
    /**
     * 获取数据库连接
     * 使用try-with-resources确保连接正确关闭
     */
    public Connection getConnection() throws SQLException {
        Connection connection = dataSource.getConnection();
        // 验证连接有效性
        if (!connection.isValid(10)) {
            throw new SQLException("Database connection is not valid");
        }
        return connection;
    }
    
    /**
     * 关闭连接池（应用程序关闭时调用）
     */
    public void shutdown() {
        if (dataSource instanceof HikariDataSource) {
            ((HikariDataSource) dataSource).close();
        }
    }
    
    /**
     * 获取数据源（用于测试或特殊需求）
     */
    public DataSource getDataSource() {
        return dataSource;
    }
}