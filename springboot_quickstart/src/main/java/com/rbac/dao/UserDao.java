package com.rbac.dao;

import com.rbac.model.entity.User;

import java.util.List;

/**
 * User数据访问接口
 * 定义用户数据访问的抽象方法
 */
public interface UserDao {
    boolean insert(User user);

    User selectById(Long id);

    List<User> selectAll();

    boolean update(User user);

    boolean delete(Long id);

    int batchDelete(List<Long> ids);

    /**
     * 添加用户
     * @param user 用户对象
     * @return 是否添加成功
     */
    boolean addUser(User user);
    
    /**
     * 根据ID获取用户
     * @param id 用户ID
     * @return 用户对象
     */
    User getUserById(Long id);

    List<User> selectByPage(int pageNum, int pageSize);

    int selectCount();

    /**
     * 根据用户名获取用户
     * @param username 用户名
     * @return 用户对象
     */
    User getUserByUsername(String username);
    

    /**
     * 获取所有用户
     * @return 用户列表
     */
    List<User> getAllUsers();
    
    /**
     * 更新用户信息
     * @param user 用户对象
     * @return 是否更新成功
     */
    boolean updateUser(User user);
    
    /**
     * 删除用户（逻辑删除）
     * @param id 用户ID
     * @return 是否删除成功
     */
    boolean deleteUser(Long id);
    
    /**
     * 批量删除用户
     * @param ids 用户ID列表
     * @return 删除成功的数量
     */
    int batchDeleteUsers(List<Long> ids);
    
    /**
     * 分页查询用户
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 用户列表
     */
    List<User> getUserListByPage(int pageNum, int pageSize);
    
    /**
     * 查询用户总数
     * @return 用户总数
     */
    int getUserCount();
}