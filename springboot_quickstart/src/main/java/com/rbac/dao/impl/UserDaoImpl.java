package com.rbac.dao.impl;

import com.rbac.dao.UserDao;
import com.rbac.model.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * User数据访问接口实现类
 * 使用JdbcTemplate操作数据库
 * 完全实现UserDao接口的所有方法
 */
@Repository
public class UserDaoImpl implements UserDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean insert(User user) {
        String sql = "INSERT INTO sys_user (username, password, nickname, email, phone, status, " +
                "create_by, create_time, update_by, update_time, is_deleted, remarks) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            int rows = jdbcTemplate.update(sql,
                    user.getUsername(),
                    user.getPassword(),
                    user.getNickname(),
                    user.getEmail(),
                    user.getPhone(),
                    user.getStatus(),
                    user.getCreateBy(),
                    user.getCreateTime(),
                    user.getUpdateBy(),
                    user.getUpdateTime(),
                    user.getIsDeleted(),
                    user.getRemarks());
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public User selectById(Long id) {
        String sql = "SELECT * FROM sys_user WHERE id = ? AND is_deleted = 0";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(User.class), id);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<User> selectAll() {
        String sql = "SELECT * FROM sys_user WHERE is_deleted = 0";
        try {
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public boolean update(User user) {
        String sql = "UPDATE sys_user SET username = ?, password = ?, nickname = ?, email = ?, " +
                "phone = ?, status = ?, update_by = ?, update_time = ?, remarks = ? WHERE id = ?";

        try {
            int rows = jdbcTemplate.update(sql,
                    user.getUsername(),
                    user.getPassword(),
                    user.getNickname(),
                    user.getEmail(),
                    user.getPhone(),
                    user.getStatus(),
                    user.getUpdateBy(),
                    user.getUpdateTime(),
                    user.getRemarks(),
                    user.getId());
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Long id) {
        String sql = "UPDATE sys_user SET is_deleted = 1, update_time = NOW() WHERE id = ?";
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
        String sql = "UPDATE sys_user SET is_deleted = 1, update_time = NOW() WHERE id = ?";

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
    public boolean addUser(User user) {
        // 复用insert方法的实现
        return insert(user);
    }

    @Override
    public User getUserById(Long id) {
        // 复用selectById方法的实现
        return selectById(id);
    }

    @Override
    public List<User> selectByPage(int pageNum, int pageSize) {
        int offset = (pageNum - 1) * pageSize;
        String sql = "SELECT * FROM sys_user WHERE is_deleted = 0 LIMIT ? OFFSET ?";

        try {
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), pageSize, offset);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public int selectCount() {
        String sql = "SELECT COUNT(*) FROM sys_user WHERE is_deleted = 0";
        try {
            return jdbcTemplate.queryForObject(sql, Integer.class);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public User getUserByUsername(String username) {
        String sql = "SELECT * FROM sys_user WHERE username = ? AND is_deleted = 0";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(User.class), username);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<User> getAllUsers() {
        // 复用selectAll方法的实现
        return selectAll();
    }

    @Override
    public boolean updateUser(User user) {
        // 复用update方法的实现
        return update(user);
    }

    @Override
    public boolean deleteUser(Long id) {
        // 复用delete方法的实现
        return delete(id);
    }

    @Override
    public int batchDeleteUsers(List<Long> ids) {
        // 复用batchDelete方法的实现
        return batchDelete(ids);
    }

    @Override
    public List<User> getUserListByPage(int pageNum, int pageSize) {
        // 复用selectByPage方法的实现
        return selectByPage(pageNum, pageSize);
    }

    @Override
    public int getUserCount() {
        // 复用selectCount方法的实现
        return selectCount();
    }
}