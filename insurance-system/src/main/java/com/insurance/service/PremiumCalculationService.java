package com.insurance.service;

import com.insurance.model.Policy;
import com.insurance.dao.InsuranceProductDAO;
import com.insurance.dao.CustomerDAO;

/**
 * 保险费用计算服务类
 * 处理保险费用计算相关的业务逻辑
 * 根据产品费率表、客户年龄、保额等信息计算保费
 */
public class PremiumCalculationService {
    // 注入保险产品数据访问对象，用于获取产品信息
    private InsuranceProductDAO productDAO;
    
    // 注入客户数据访问对象，用于获取客户信息
    private CustomerDAO customerDAO;
    
    /**
     * 构造函数，初始化PremiumCalculationService
     * @param productDAO 保险产品数据访问对象
     * @param customerDAO 客户数据访问对象
     */
    public PremiumCalculationService(InsuranceProductDAO productDAO, CustomerDAO customerDAO) {
        this.productDAO = productDAO;
        this.customerDAO = customerDAO;
    }
    
    /**
     * 计算保单的年度保费
     * 根据产品费率表、客户年龄、保额等信息计算保费
     * @param policy 保单对象
     * @return 计算出的年度保费
     */
    public double calculateAnnualPremium(Policy policy) {
        // 获取保单相关的产品ID和客户ID
        int productId = policy.getProductId();
        int customerId = policy.getCustomerId();
        
        // 根据保额计算保费
        Double coverageAmount = policy.getCoverageAmount();
        
        // 如果保额为空，返回0
        if (coverageAmount == null) {
            return 0.0;
        }
        
        // 简化的保费计算逻辑（实际业务中会更复杂）
        // 这里使用一个简单的计算方式作为示例
        double baseRate = 0.01; // 基础费率
        double ageFactor = 1.0; // 年龄因子
        
        // 根据保额计算保费
        double premium = coverageAmount * baseRate * ageFactor;
        
        return premium;
    }
    
    /**
     * 计算保单的月度保费
     * @param policy 保单对象
     * @return 计算出的月度保费
     */
    public double calculateMonthlyPremium(Policy policy) {
        // 先计算年度保费
        double annualPremium = calculateAnnualPremium(policy);
        
        // 将年度保费转换为月度保费
        return annualPremium / 12;
    }
    
    /**
     * 计算保单的季度保费
     * @param policy 保单对象
     * @return 计算出的季度保费
     */
    public double calculateQuarterlyPremium(Policy policy) {
        // 先计算年度保费
        double annualPremium = calculateAnnualPremium(policy);
        
        // 将年度保费转换为季度保费
        return annualPremium / 4;
    }
    
    /**
     * 根据不同缴费频率计算保费
     * @param policy 保单对象
     * @param frequency 缴费频率 (monthly, quarterly, half_yearly, yearly)
     * @return 计算出的保费
     */
    public double calculatePremiumByFrequency(Policy policy, String frequency) {
        // 根据缴费频率计算保费
        switch (frequency) {
            case "monthly":
                return calculateMonthlyPremium(policy);
            case "quarterly":
                return calculateQuarterlyPremium(policy);
            case "half_yearly":
                return calculateAnnualPremium(policy) / 2;
            case "yearly":
                return calculateAnnualPremium(policy);
            default:
                // 默认返回年度保费
                return calculateAnnualPremium(policy);
        }
    }
}