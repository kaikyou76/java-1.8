package com.insurance.service;

import com.insurance.model.Policy;
import com.insurance.dao.PolicyDAO;
import java.util.Date;

/**
 * 保单状态管理服务类
 * 处理保单状态变更相关的业务逻辑
 * 包括保单生效、失效、满期等状态管理
 */
public class PolicyStatusService {
    // 注入保单数据访问对象，用于更新保单状态
    private PolicyDAO policyDAO;
    
    /**
     * 构造函数，初始化PolicyStatusService
     * @param policyDAO 保单数据访问对象
     */
    public PolicyStatusService(PolicyDAO policyDAO) {
        this.policyDAO = policyDAO;
    }
    
    /**
     * 激活保单
     * 将保单状态设置为active
     * @param policy 保单对象
     * @return 操作成功返回true，否则返回false
     */
    public boolean activatePolicy(Policy policy) {
        // 设置保单状态为激活
        policy.setPolicyStatus("active");
        
        // 更新保单信息
        return policyDAO.updatePolicy(policy);
    }
    
    /**
     * 使保单失效
     * 将保单状态设置为lapsed
     * @param policy 保单对象
     * @return 操作成功返回true，否则返回false
     */
    public boolean lapsePolicy(Policy policy) {
        // 设置保单状态为失效
        policy.setPolicyStatus("lapsed");
        
        // 更新保单信息
        return policyDAO.updatePolicy(policy);
    }
    
    /**
     * 使保单满期
     * 将保单状态设置为matured
     * @param policy 保单对象
     * @return 操作成功返回true，否则返回false
     */
    public boolean maturePolicy(Policy policy) {
        // 设置保单状态为满期
        policy.setPolicyStatus("matured");
        
        // 更新保单信息
        return policyDAO.updatePolicy(policy);
    }
    
    /**
     * 检查保单是否即将到期
     * @param policy 保单对象
     * @param days 提前天数
     * @return 即将到期返回true，否则返回false
     */
    public boolean isPolicyExpiringSoon(Policy policy, int days) {
        // 获取保单结束日期
        Date endDate = policy.getPolicyEndDate();
        
        // 如果结束日期为空，返回false
        if (endDate == null) {
            return false;
        }
        
        // 计算提前天数后的日期
        Date checkDate = new Date(System.currentTimeMillis() + days * 24 * 60 * 60 * 1000L);
        
        // 检查保单是否即将到期
        return endDate.before(checkDate);
    }
    
    /**
     * 检查保单是否已过期
     * @param policy 保单对象
     * @return 已过期返回true，否则返回false
     */
    public boolean isPolicyExpired(Policy policy) {
        // 获取保单结束日期
        Date endDate = policy.getPolicyEndDate();
        
        // 如果结束日期为空，返回false
        if (endDate == null) {
            return false;
        }
        
        // 获取当前日期
        Date currentDate = new Date();
        
        // 检查保单是否已过期
        return endDate.before(currentDate);
    }
    
    /**
     * 检查保单是否需要缴费
     * @param policy 保单对象
     * @return 需要缴费返回true，否则返回false
     */
    public boolean isPremiumDue(Policy policy) {
        // 获取下次缴费日期
        Date nextPremiumDue = policy.getNextPremiumDue();
        
        // 如果下次缴费日期为空，返回false
        if (nextPremiumDue == null) {
            return false;
        }
        
        // 获取当前日期
        Date currentDate = new Date();
        
        // 检查是否到了缴费日期
        return !nextPremiumDue.after(currentDate);
    }
}