package com.insurance.controller;

import com.insurance.model.Policy;
import com.insurance.service.PolicyService;
import java.util.List;

/**
 * 保单控制器类
 * 处理与保单相关的HTTP请求
 * 这是MVC架构中的控制器层，负责接收请求、调用服务层处理业务逻辑、返回响应
 */
public class PolicyController {
    // 注入保单服务实例，用于处理保单相关业务逻辑
    private PolicyService policyService;
    
    /**
     * 构造函数，初始化PolicyController
     * @param policyService 保单服务实例
     */
    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }
    
    /**
     * 处理创建保单请求
     * @param policy 保单对象
     * @return 创建成功返回true，否则返回false
     */
    public boolean handleCreatePolicy(Policy policy) {
        // 验证保单信息
        if (!policyService.validatePolicy(policy)) {
            return false;
        }
        
        // 计算年度保费
        double annualPremium = policyService.calculateAnnualPremium(policy);
        policy.setAnnualPremium(annualPremium);
        
        // 调用服务层创建保单
        return policyService.createPolicy(policy);
    }
    
    /**
     * 处理更新保单信息请求
     * @param policy 保单对象
     * @return 更新成功返回true，否则返回false
     */
    public boolean handleUpdatePolicy(Policy policy) {
        // 验证保单信息
        if (!policyService.validatePolicy(policy)) {
            return false;
        }
        
        // 调用服务层更新保单信息
        return policyService.updatePolicy(policy);
    }
    
    /**
     * 处理删除保单请求
     * @param policyId 保单ID
     * @return 删除成功返回true，否则返回false
     */
    public boolean handleDeletePolicy(int policyId) {
        // 调用服务层删除保单
        return policyService.deletePolicy(policyId);
    }
    
    /**
     * 处理根据ID获取保单信息请求
     * @param policyId 保单ID
     * @return 保单对象，如果未找到返回null
     */
    public Policy handleGetPolicyById(int policyId) {
        // 调用服务层获取保单信息
        return policyService.getPolicyById(policyId);
    }
    
    /**
     * 处理根据保单号获取保单信息请求
     * @param policyNumber 保单号
     * @return 保单对象，如果未找到返回null
     */
    public Policy handleGetPolicyByNumber(String policyNumber) {
        // 调用服务层获取保单信息
        return policyService.getPolicyByNumber(policyNumber);
    }
    
    /**
     * 处理根据客户ID获取保单请求
     * @param customerId 客户ID
     * @return 保单对象列表
     */
    public List<Policy> handleGetPoliciesByCustomerId(int customerId) {
        // 调用服务层获取客户的所有保单
        return policyService.getPoliciesByCustomerId(customerId);
    }
    
    /**
     * 处理获取所有保单请求
     * @return 保单对象列表
     */
    public List<Policy> handleGetAllPolicies() {
        // 调用服务层获取所有保单
        return policyService.getAllPolicies();
    }
}