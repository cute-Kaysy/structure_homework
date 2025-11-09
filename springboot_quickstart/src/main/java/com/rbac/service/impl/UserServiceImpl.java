package com.rbac.service.impl;

import com.rbac.service.UserService;
import com.rbac.model.entity.User;
import com.rbac.dao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * User服务接口实现类
 * 负责用户业务逻辑处理
 */
@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserDao userDao;

    @Override
    public boolean addUser(User user) {
        // 业务逻辑处理
        // 例如：验证用户数据、密码加密等
        return userDao.addUser(user);
    }

    @Override
    public User getUserById(Long id) {
        // 业务逻辑处理
        return userDao.getUserById(id);
    }

    @Override
    public User getUserByUsername(String username) {
        // 业务逻辑处理
        return userDao.getUserByUsername(username);
    }

    @Override
    public List<User> getAllUsers() {
        // 业务逻辑处理
        return userDao.getAllUsers();
    }

    @Override
    public boolean updateUser(User user) {
        // 业务逻辑处理
        // 例如：验证更新权限、数据一致性检查等
        return userDao.updateUser(user);
    }

    @Override
    public boolean deleteUser(Long id) {
        // 业务逻辑处理
        // 例如：验证删除权限、关联数据处理等
        return userDao.deleteUser(id);
    }

    @Override
    public int batchDeleteUsers(List<Long> ids) {
        // 业务逻辑处理
        // 例如：验证批量删除权限、批量处理逻辑等
        return userDao.batchDeleteUsers(ids);
    }

    @Override
    public List<User> getUserListByPage(int pageNum, int pageSize) {
        // 业务逻辑处理
        // 例如：分页参数校验等
        return userDao.getUserListByPage(pageNum, pageSize);
    }

    @Override
    public int getUserCount() {
        // 业务逻辑处理
        return userDao.getUserCount();
    }
}