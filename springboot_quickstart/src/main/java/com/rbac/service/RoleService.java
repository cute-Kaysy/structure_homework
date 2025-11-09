package com.rbac.service;

import com.rbac.model.entity.Role;

import java.util.List;

/**
 * Role服务接口
 * 定义角色业务逻辑的抽象方法
 */
public interface RoleService {
    /**
     * 添加角色
     * @param role 角色对象
     * @return 是否添加成功
     */
    boolean addRole(Role role);
    
    /**
     * 根据ID获取角色
     * @param id 角色ID
     * @return 角色对象
     */
    Role getRoleById(Long id);
    
    /**
     * 根据角色名获取角色
     * @param roleName 角色名
     * @return 角色对象
     */
    Role getRoleByName(String roleName);
    
    /**
     * 根据角色代码获取角色
     * @param roleCode 角色代码
     * @return 角色对象
     */
    Role getRoleByCode(String roleCode);
    
    /**
     * 获取所有角色
     * @return 角色列表
     */
    List<Role> getAllRoles();
    
    /**
     * 更新角色信息
     * @param role 角色对象
     * @return 是否更新成功
     */
    boolean updateRole(Role role);
    
    /**
     * 删除角色（逻辑删除）
     * @param id 角色ID
     * @return 是否删除成功
     */
    boolean deleteRole(Long id);
    
    /**
     * 批量删除角色
     * @param ids 角色ID列表
     * @return 删除成功的数量
     */
    int batchDeleteRoles(List<Long> ids);
    
    /**
     * 分页查询角色
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 角色列表
     */
    List<Role> getRoleListByPage(int pageNum, int pageSize);
    
    /**
     * 查询角色总数
     * @return 角色总数
     */
    int getRoleCount();
}