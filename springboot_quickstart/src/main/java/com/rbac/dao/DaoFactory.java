package com.rbac.dao;

/**
 * DAO抽象工厂接口
 * 定义创建各种DAO实例的方法
 */
public interface DaoFactory {
    /**
     * 获取用户DAO实例
     * @return UserDao实例
     */
    UserDao getUserDao();
    
    /**
     * 获取角色DAO实例
     * @return RoleDao实例
     */
    RoleDao getRoleDao();
    
    /**
     * 获取权限DAO实例
     * @return PermissionDao实例
     */
    PermissionDao getPermissionDao();
}