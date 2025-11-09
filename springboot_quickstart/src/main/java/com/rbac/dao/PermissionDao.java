package com.rbac.dao;

import com.rbac.model.entity.Permission;

import java.util.List;

public interface PermissionDao {
    boolean insert(Permission permission);

    Permission selectById(Long id);

    List<Permission> selectAll();

    boolean update(Permission permission);

    boolean delete(Long id);

    int batchDelete(List<Long> ids);

    List<Permission> selectByPage(int pageNum, int pageSize);

    int selectCount();

    Permission getPermissionByName(String permissionName);

    Permission getPermissionByCode(String code);

    List<Permission> getPermissionsByRoleId(Long roleId);
}
