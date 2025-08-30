package com.insurance.dao;

import com.insurance.model.Policy;
import java.util.List;

/**
 * 保单数据访问接口
 * 定义了对保单信息进行增删改查操作的方法
 */
public interface PolicyDAO {
    /**
     * 插入新的保单信息
     * @param policy 保单对象
     * @return 插入成功返回true，否则返回false
     */
    boolean insertPolicy(Policy policy);
    
    /**
     * 根据保单ID更新保单信息
     * @param policy 保单对象
     * @return 更新成功返回true，否则返回false
     */
    boolean updatePolicy(Policy policy);
    
    /**
     * 根据保单ID删除保单信息
     * @param policyId 保单ID
     * @return 删除成功返回true，否则返回false
     */
    boolean deletePolicy(int policyId);
    
    /**
     * 根据保单ID查询保单信息
     * @param policyId 保单ID
     * @return 保单对象，如果未找到返回null
     */
    Policy getPolicyById(int policyId);
    
    /**
     * 根据保单号查询保单信息
     * @param policyNumber 保单号
     * @return 保单对象，如果未找到返回null
     */
    Policy getPolicyByNumber(String policyNumber);
    
    /**
     * 根据客户ID查询该客户的所有保单
     * @param customerId 客户ID
     * @return 保单对象列表
     */
    List<Policy> getPoliciesByCustomerId(int customerId);
    
    /**
     * 根据产品ID查询使用该产品的所有保单
     * @param productId 产品ID
     * @return 保单对象列表
     */
    List<Policy> getPoliciesByProductId(int productId);
    
    /**
     * 获取所有保单信息
     * @return 保单对象列表
     */
    List<Policy> getAllPolicies();
}