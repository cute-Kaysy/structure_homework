package com.rbac.service.impl;

import com.rbac.service.RoleService;
import com.rbac.model.entity.Role;
import com.rbac.dao.RoleDao;
import com.rbac.dao.DaoFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Role服务接口实现类
 * 负责角色业务逻辑处理
 */
@Service
public class RoleServiceImpl implements RoleService {
    
    @Autowired
    private DaoFactory daoFactory;

    @Override
    public boolean addRole(Role role) {
        // 业务逻辑处理
        // 例如：验证角色数据、权限检查等
        RoleDao roleDao = daoFactory.getRoleDao();
        return roleDao.insert(role);
    }

    @Override
    public Role getRoleById(Long id) {
        // 业务逻辑处理
        RoleDao roleDao = daoFactory.getRoleDao();
        return roleDao.selectById(id);
    }

    @Override
    public Role getRoleByName(String roleName) {
        // 业务逻辑处理
        RoleDao roleDao = daoFactory.getRoleDao();
        return roleDao.getRoleByName(roleName);
    }

    @Override
    public Role getRoleByCode(String roleCode) {
        // 业务逻辑处理
        RoleDao roleDao = daoFactory.getRoleDao();
        return roleDao.getRoleByCode(roleCode);
    }

    @Override
    public List<Role> getAllRoles() {
        // 业务逻辑处理
        RoleDao roleDao = daoFactory.getRoleDao();
        return roleDao.selectAll();
    }

    @Override
    public boolean updateRole(Role role) {
        // 业务逻辑处理
        // 例如：验证更新权限、数据一致性检查等
        RoleDao roleDao = daoFactory.getRoleDao();
        return roleDao.update(role);
    }

    @Override
    public boolean deleteRole(Long id) {
        // 业务逻辑处理
        // 例如：验证删除权限、关联数据处理等
        RoleDao roleDao = daoFactory.getRoleDao();
        return roleDao.delete(id);
    }

    @Override
    public int batchDeleteRoles(List<Long> ids) {
        // 业务逻辑处理
        // 例如：验证批量删除权限、批量处理逻辑等
        RoleDao roleDao = daoFactory.getRoleDao();
        return roleDao.batchDelete(ids);
    }

    @Override
    public List<Role> getRoleListByPage(int pageNum, int pageSize) {
        // 业务逻辑处理
        // 例如：分页参数校验等
        RoleDao roleDao = daoFactory.getRoleDao();
        return roleDao.selectByPage(pageNum, pageSize);
    }

    @Override
    public int getRoleCount() {
        // 业务逻辑处理
        RoleDao roleDao = daoFactory.getRoleDao();
        return roleDao.selectCount();
    }
}