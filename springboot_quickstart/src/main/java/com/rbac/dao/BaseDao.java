package com.rbac.dao;

import java.util.List;

/**
 * 基础DAO接口
 * 定义所有实体类的通用CRUD操作
 * @param <T> 实体类型
 * @param <ID> 主键类型
 */
public interface BaseDao<T, ID> {
    /**
     * 添加实体
     * @param entity 实体对象
     * @return 是否添加成功
     */
    boolean insert(T entity);
    
    /**
     * 根据ID获取实体
     * @param id 主键ID
     * @return 实体对象
     */
    T selectById(ID id);
    
    /**
     * 获取所有实体
     * @return 实体列表
     */
    List<T> selectAll();
    
    /**
     * 更新实体
     * @param entity 实体对象
     * @return 是否更新成功
     */
    boolean update(T entity);
    
    /**
     * 删除实体（逻辑删除）
     * @param id 主键ID
     * @return 是否删除成功
     */
    boolean delete(ID id);
    
    /**
     * 批量删除实体
     * @param ids 主键ID列表
     * @return 删除成功的数量
     */
    int batchDelete(List<ID> ids);
    
    /**
     * 分页查询
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 实体列表
     */
    List<T> selectByPage(int pageNum, int pageSize);
    
    /**
     * 查询总数
     * @return 实体总数
     */
    int selectCount();
}