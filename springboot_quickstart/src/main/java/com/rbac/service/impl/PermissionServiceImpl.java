package com.rbac.service.impl;

import com.rbac.service.PermissionService;
import com.rbac.model.entity.Permission;
import com.rbac.dao.PermissionDao;
import com.rbac.dao.DaoFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Permission服务接口实现类
 * 负责权限业务逻辑处理
 */
@Service
public class PermissionServiceImpl implements PermissionService {
    
    @Autowired
    private DaoFactory daoFactory;

    @Override
    public boolean addPermission(Permission permission) {
        // 业务逻辑处理
        // 例如：验证权限数据、权限检查等
        PermissionDao permissionDao = daoFactory.getPermissionDao();
        return permissionDao.insert(permission);
    }

    @Override
    public Permission getPermissionById(Long id) {
        // 业务逻辑处理
        PermissionDao permissionDao = daoFactory.getPermissionDao();
        return permissionDao.selectById(id);
    }

    @Override
    public Permission getPermissionByName(String permissionName) {
        // 业务逻辑处理
        PermissionDao permissionDao = daoFactory.getPermissionDao();
        return permissionDao.getPermissionByName(permissionName);
    }

    @Override
    public Permission getPermissionByCode(String code) {
        // 业务逻辑处理
        PermissionDao permissionDao = daoFactory.getPermissionDao();
        return permissionDao.getPermissionByCode(code);
    }

    @Override
    public List<Permission> getAllPermissions() {
        // 业务逻辑处理
        PermissionDao permissionDao = daoFactory.getPermissionDao();
        return permissionDao.selectAll();
    }

    @Override
    public boolean updatePermission(Permission permission) {
        // 业务逻辑处理
        // 例如：验证更新权限、数据一致性检查等
        PermissionDao permissionDao = daoFactory.getPermissionDao();
        return permissionDao.update(permission);
    }

    @Override
    public boolean deletePermission(Long id) {
        // 业务逻辑处理
        // 例如：验证删除权限、关联数据处理等
        PermissionDao permissionDao = daoFactory.getPermissionDao();
        return permissionDao.delete(id);
    }

    @Override
    public int batchDeletePermissions(List<Long> ids) {
        // 业务逻辑处理
        // 例如：验证批量删除权限、批量处理逻辑等
        PermissionDao permissionDao = daoFactory.getPermissionDao();
        return permissionDao.batchDelete(ids);
    }

    @Override
    public List<Permission> getPermissionListByPage(int pageNum, int pageSize) {
        // 业务逻辑处理
        // 例如：分页参数校验等
        PermissionDao permissionDao = daoFactory.getPermissionDao();
        return permissionDao.selectByPage(pageNum, pageSize);
    }

    @Override
    public int getPermissionCount() {
        // 业务逻辑处理
        PermissionDao permissionDao = daoFactory.getPermissionDao();
        return permissionDao.selectCount();
    }

    @Override
    public List<Permission> getPermissionsByRoleId(Long roleId) {
        // 业务逻辑处理
        PermissionDao permissionDao = daoFactory.getPermissionDao();
        return permissionDao.getPermissionsByRoleId(roleId);
    }
}