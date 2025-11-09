package com.rbac.dao.impl;

import com.rbac.dao.PermissionDao;
import com.rbac.model.entity.Permission;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Permission数据访问接口实现类
 * 使用JdbcTemplate操作数据库
 */
@Repository
public class PermissionDaoImpl implements PermissionDao {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean insert(Permission permission) {
        String sql = "INSERT INTO sys_permission (name, code, type, url, parent_id, icon, order_num, status, " +
                "create_by, create_time, update_by, update_time, is_deleted, remarks) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            int rows = jdbcTemplate.update(sql,
                    permission.getPermissionName(),
                    permission.getCode(),
                    permission.getType(),
                    permission.getPath(),
                    permission.getParentId(),
                    permission.getIcon(),
                    permission.getSortOrder(),
                    permission.getCreateBy(),
                    permission.getCreateTime(),
                    permission.getUpdateBy(),
                    permission.getUpdateTime(),
                    permission.getIsDeleted()
                    );
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Permission selectById(Long id) {
        String sql = "SELECT * FROM sys_permission WHERE id = ? AND is_deleted = 0";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Permission.class), id);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<Permission> selectAll() {
        String sql = "SELECT * FROM sys_permission WHERE is_deleted = 0";
        try {
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Permission.class));
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public boolean update(Permission permission) {
        String sql = "UPDATE sys_permission SET name = ?, code = ?, type = ?, url = ?, " +
                "parent_id = ?, icon = ?, order_num = ?, status = ?, update_by = ?, update_time = ?, remarks = ? WHERE id = ?";
        
        try {
            int rows = jdbcTemplate.update(sql,
                    permission.getCode(),
                    permission.getType(),
                    permission.getParentId(),
                    permission.getIcon(),

                    permission.getUpdateBy(),
                    permission.getUpdateTime(),

                    permission.getId());
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Long id) {
        String sql = "UPDATE sys_permission SET is_deleted = 1, update_time = NOW() WHERE id = ?";
        try {
            int rows = jdbcTemplate.update(sql, id);
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public int batchDelete(List<Long> ids) {
        String sql = "UPDATE sys_permission SET is_deleted = 1, update_time = NOW() WHERE id = ?";
        
        try {
            List<Object[]> batchArgs = new ArrayList<>();
            for (Long id : ids) {
                batchArgs.add(new Object[]{id});
            }
            int[] rows = jdbcTemplate.batchUpdate(sql, batchArgs);
            return rows.length;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public List<Permission> selectByPage(int pageNum, int pageSize) {
        int offset = (pageNum - 1) * pageSize;
        String sql = "SELECT * FROM sys_permission WHERE is_deleted = 0 LIMIT ? OFFSET ?";
        
        try {
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Permission.class), pageSize, offset);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public int selectCount() {
        String sql = "SELECT COUNT(*) FROM sys_permission WHERE is_deleted = 0";
        try {
            return jdbcTemplate.queryForObject(sql, Integer.class);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public Permission getPermissionByName(String permissionName) {
        String sql = "SELECT * FROM sys_permission WHERE name = ? AND is_deleted = 0";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Permission.class), permissionName);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public Permission getPermissionByCode(String code) {
        String sql = "SELECT * FROM sys_permission WHERE code = ? AND is_deleted = 0";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Permission.class), code);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<Permission> getPermissionsByRoleId(Long roleId) {
        String sql = "SELECT p.* FROM sys_permission p " +
                "INNER JOIN sys_role_permission rp ON p.id = rp.permission_id " +
                "WHERE rp.role_id = ? AND p.is_deleted = 0";
        try {
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Permission.class), roleId);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}