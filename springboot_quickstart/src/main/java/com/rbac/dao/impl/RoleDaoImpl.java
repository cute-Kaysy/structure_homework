package com.rbac.dao.impl;

import com.rbac.dao.RoleDao;
import com.rbac.model.entity.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * MySQL数据库的RoleDAO实现
 * 处理MySQL数据库的SQL方言
 */
@Repository("mySqlRoleDao")
public class RoleDaoImpl implements RoleDao {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean insert(Role role) {
        String sql = "INSERT INTO sys_role (role_name, role_code, parent_id, description, " +
                "create_by, create_time, update_by, update_time, is_deleted) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            int rows = jdbcTemplate.update(sql, 
                    role.getRoleName(), 
                    role.getRoleCode(), 
                    role.getParentId(), 
                    role.getDescription(), 
                    role.getCreateBy(), 
                    role.getCreateTime(), 
                    role.getUpdateBy(), 
                    role.getUpdateTime(), 
                    role.getIsDeleted());
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Role selectById(Long id) {
        String sql = "SELECT * FROM sys_role WHERE id = ? AND is_deleted = 0";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Role.class), id);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<Role> selectAll() {
        String sql = "SELECT * FROM sys_role WHERE is_deleted = 0";
        try {
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Role.class));
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public boolean update(Role role) {
        String sql = "UPDATE sys_role SET role_name = ?, role_code = ?, parent_id = ?, description = ?, " +
                "update_by = ?, update_time = ? WHERE id = ?";
        
        try {
            int rows = jdbcTemplate.update(sql, 
                    role.getRoleName(), 
                    role.getRoleCode(), 
                    role.getParentId(), 
                    role.getDescription(), 
                    role.getUpdateBy(), 
                    role.getUpdateTime(), 
                    role.getId());
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Long id) {
        String sql = "UPDATE sys_role SET is_deleted = 1, update_time = NOW() WHERE id = ?";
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
        String sql = "UPDATE sys_role SET is_deleted = 1, update_time = NOW() WHERE id = ?";
        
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
    public List<Role> selectByPage(int pageNum, int pageSize) {
        int offset = (pageNum - 1) * pageSize;
        String sql = "SELECT * FROM sys_role WHERE is_deleted = 0 LIMIT ? OFFSET ?";
        
        try {
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Role.class), pageSize, offset);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public int selectCount() {
        String sql = "SELECT COUNT(*) FROM sys_role WHERE is_deleted = 0";
        try {
            return jdbcTemplate.queryForObject(sql, Integer.class);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public Role getRoleByName(String roleName) {
        String sql = "SELECT * FROM sys_role WHERE role_name = ? AND is_deleted = 0";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Role.class), roleName);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public Role getRoleByCode(String roleCode) {
        String sql = "SELECT * FROM sys_role WHERE role_code = ? AND is_deleted = 0";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Role.class), roleCode);
        } catch (Exception e) {
            return null;
        }
    }
}