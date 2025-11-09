package com.rbac.dao.factory;

import com.rbac.dao.DaoFactory;
import com.rbac.dao.PermissionDao;
import com.rbac.dao.RoleDao;
import com.rbac.dao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/**
 * PostgreSQL数据库DAO工厂实现
 * 负责创建PostgreSQL数据库的DAO实例
 */
@Component
public class PostgreSqlDaoFactory implements DaoFactory {
    
    @Autowired
    //@Qualifier("postgreSqlUserDao")
    private UserDao userDao;
    
    @Autowired
   // @Qualifier("postgreSqlRoleDao")
    private RoleDao roleDao;
    
    @Autowired
   // @Qualifier("postgreSqlPermissionDao")
    private PermissionDao permissionDao;
    
    @Override
    public UserDao getUserDao() {
        return userDao;
    }
    
    @Override
    public RoleDao getRoleDao() {
        return roleDao;
    }
    
    @Override
    public PermissionDao getPermissionDao() {
        return permissionDao;
    }
}