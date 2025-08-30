package com.insurance.service;

import com.insurance.model.Policy;
import java.util.List;

/**
 * 保单服务接口
 * 定义了处理保单相关业务逻辑的方法
 */
public interface PolicyService {
    /**
     * 创建新保单
     * @param policy 保单对象
     * @return 创建成功返回true，否则返回false
     */
    boolean createPolicy(Policy policy);
    
    /**
     * 更新保单信息
     * @param policy 保单对象
     * @return 更新成功返回true，否则返回false
     */
    boolean updatePolicy(Policy policy);
    
    /**
     * 删除保单信息
     * @param policyId 保单ID
     * @return 删除成功返回true，否则返回false
     */
    boolean deletePolicy(int policyId);
    
    /**
     * 根据保单ID获取保单信息
     * @param policyId 保单ID
     * @return 保单对象，如果未找到返回null
     */
    Policy getPolicyById(int policyId);
    
    /**
     * 根据保单号获取保单信息
     * @param policyNumber 保单号
     * @return 保单对象，如果未找到返回null
     */
    Policy getPolicyByNumber(String policyNumber);
    
    /**
     * 根据客户ID获取该客户的所有保单
     * @param customerId 客户ID
     * @return 保单对象列表
     */
    List<Policy> getPoliciesByCustomerId(int customerId);
    
    /**
     * 根据产品ID获取使用该产品的所有保单
     * @param productId 产品ID
     * @return 保单对象列表
     */
    List<Policy> getPoliciesByProductId(int productId);
    
    /**
     * 获取所有保单信息
     * @return 保单对象列表
     */
    List<Policy> getAllPolicies();
    
    /**
     * 计算保单的年度保费
     * @param policy 保单对象
     * @return 计算出的年度保费
     */
    double calculateAnnualPremium(Policy policy);
    
    /**
     * 验证保单信息是否完整有效
     * @param policy 保单对象
     * @return 验证通过返回true，否则返回false
     */
    boolean validatePolicy(Policy policy);
}