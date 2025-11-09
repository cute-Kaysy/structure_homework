package com.rbac.service;

import com.rbac.model.entity.Permission;

import java.util.List;

/**
 * Permission服务接口
 * 定义权限业务逻辑的抽象方法
 */
public interface PermissionService {
    /**
     * 添加权限
     * @param permission 权限对象
     * @return 是否添加成功
     */
    boolean addPermission(Permission permission);
    
    /**
     * 根据ID获取权限
     * @param id 权限ID
     * @return 权限对象
     */
    Permission getPermissionById(Long id);
    
    /**
     * 根据权限名获取权限
     * @param permissionName 权限名
     * @return 权限对象
     */
    Permission getPermissionByName(String permissionName);
    
    /**
     * 根据权限代码获取权限
     * @param code 权限代码
     * @return 权限对象
     */
    Permission getPermissionByCode(String code);
    
    /**
     * 获取所有权限
     * @return 权限列表
     */
    List<Permission> getAllPermissions();
    
    /**
     * 更新权限信息
     * @param permission 权限对象
     * @return 是否更新成功
     */
    boolean updatePermission(Permission permission);
    
    /**
     * 删除权限（逻辑删除）
     * @param id 权限ID
     * @return 是否删除成功
     */
    boolean deletePermission(Long id);
    
    /**
     * 批量删除权限
     * @param ids 权限ID列表
     * @return 删除成功的数量
     */
    int batchDeletePermissions(List<Long> ids);
    
    /**
     * 分页查询权限
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 权限列表
     */
    List<Permission> getPermissionListByPage(int pageNum, int pageSize);
    
    /**
     * 查询权限总数
     * @return 权限总数
     */
    int getPermissionCount();
    
    /**
     * 根据角色ID获取权限列表
     * @param roleId 角色ID
     * @return 权限列表
     */
    List<Permission> getPermissionsByRoleId(Long roleId);
}