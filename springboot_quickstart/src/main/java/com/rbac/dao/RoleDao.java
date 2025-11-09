package com.rbac.dao;

import com.rbac.model.entity.Role;

/**
 * Role数据访问接口
 * 扩展自BaseDao，包含角色特定的数据库操作
 */
public interface RoleDao extends BaseDao<Role, Long> {
    
    /**
     * 根据角色名称获取角色
     * @param roleName 角色名称
     * @return 角色对象
     */
    Role getRoleByName(String roleName);
    
    /**
     * 根据角色代码获取角色
     * @param code 角色代码
     * @return 角色对象
     */
    Role getRoleByCode(String code);
}