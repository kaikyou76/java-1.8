package com.insurance.model;

import java.util.Date;

/**
 * 保单模型类
 * 对应数据库中的policies表
 * 用于存储和操作保单的基本信息
 */
public class Policy {
    // 保单ID，主键，自增长
    private int policyId;
    
    // 保单号，唯一标识一个保单
    private String policyNumber;
    
    // 客户ID，关联customers表
    private int customerId;
    
    // 产品ID，关联insurance_products表
    private int productId;
    
    // 投保人姓名
    private String policyholderName;
    
    // 被保险人姓名
    private String insuredName;
    
    // 被保险人出生日期
    private Date insuredDob;
    
    // 保额
    private Double coverageAmount;
    
    // 年保费
    private Double annualPremium;
    
    // 缴费期限
    private Integer premiumPeriod;
    
    // 保险期限
    private Integer insurancePeriod;
    
    // 保单状态，active-有效, inactive-无效, lapsed-失效, matured-满期
    private String policyStatus;
    
    // 保单生效日期
    private Date policyStartDate;
    
    // 保单结束日期
    private Date policyEndDate;
    
    // 缴费频率，monthly-月缴, quarterly-季缴, half_yearly-半年缴, yearly-年缴
    private String paymentFrequency;
    
    // 下次缴费日期
    private Date nextPremiumDue;
    
    // 记录创建时间
    private Date createdAt;
    
    // 记录更新时间
    private Date updatedAt;
    
    // 以下是各个属性的getter和setter方法
    
    /**
     * 获取保单ID
     * @return 保单ID
     */
    public int getPolicyId() {
        return policyId;
    }
    
    /**
     * 设置保单ID
     * @param policyId 保单ID
     */
    public void setPolicyId(int policyId) {
        this.policyId = policyId;
    }
    
    /**
     * 获取保单号
     * @return 保单号
     */
    public String getPolicyNumber() {
        return policyNumber;
    }
    
    /**
     * 设置保单号
     * @param policyNumber 保单号
     */
    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }
    
    /**
     * 获取客户ID
     * @return 客户ID
     */
    public int getCustomerId() {
        return customerId;
    }
    
    /**
     * 设置客户ID
     * @param customerId 客户ID
     */
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
    
    /**
     * 获取产品ID
     * @return 产品ID
     */
    public int getProductId() {
        return productId;
    }
    
    /**
     * 设置产品ID
     * @param productId 产品ID
     */
    public void setProductId(int productId) {
        this.productId = productId;
    }
    
    /**
     * 获取投保人姓名
     * @return 投保人姓名
     */
    public String getPolicyholderName() {
        return policyholderName;
    }
    
    /**
     * 设置投保人姓名
     * @param policyholderName 投保人姓名
     */
    public void setPolicyholderName(String policyholderName) {
        this.policyholderName = policyholderName;
    }
    
    /**
     * 获取被保险人姓名
     * @return 被保险人姓名
     */
    public String getInsuredName() {
        return insuredName;
    }
    
    /**
     * 设置被保险人姓名
     * @param insuredName 被保险人姓名
     */
    public void setInsuredName(String insuredName) {
        this.insuredName = insuredName;
    }
    
    /**
     * 获取被保险人出生日期
     * @return 被保险人出生日期
     */
    public Date getInsuredDob() {
        return insuredDob;
    }
    
    /**
     * 设置被保险人出生日期
     * @param insuredDob 被保险人出生日期
     */
    public void setInsuredDob(Date insuredDob) {
        this.insuredDob = insuredDob;
    }
    
    /**
     * 获取保额
     * @return 保额
     */
    public Double getCoverageAmount() {
        return coverageAmount;
    }
    
    /**
     * 设置保额
     * @param coverageAmount 保额
     */
    public void setCoverageAmount(Double coverageAmount) {
        this.coverageAmount = coverageAmount;
    }
    
    /**
     * 获取年保费
     * @return 年保费
     */
    public Double getAnnualPremium() {
        return annualPremium;
    }
    
    /**
     * 设置年保费
     * @param annualPremium 年保费
     */
    public void setAnnualPremium(Double annualPremium) {
        this.annualPremium = annualPremium;
    }
    
    /**
     * 获取缴费期限
     * @return 缴费期限
     */
    public Integer getPremiumPeriod() {
        return premiumPeriod;
    }
    
    /**
     * 设置缴费期限
     * @param premiumPeriod 缴费期限
     */
    public void setPremiumPeriod(Integer premiumPeriod) {
        this.premiumPeriod = premiumPeriod;
    }
    
    /**
     * 获取保险期限
     * @return 保险期限
     */
    public Integer getInsurancePeriod() {
        return insurancePeriod;
    }
    
    /**
     * 设置保险期限
     * @param insurancePeriod 保险期限
     */
    public void setInsurancePeriod(Integer insurancePeriod) {
        this.insurancePeriod = insurancePeriod;
    }
    
    /**
     * 获取保单状态
     * @return 保单状态
     */
    public String getPolicyStatus() {
        return policyStatus;
    }
    
    /**
     * 设置保单状态
     * @param policyStatus 保单状态
     */
    public void setPolicyStatus(String policyStatus) {
        this.policyStatus = policyStatus;
    }
    
    /**
     * 获取保单生效日期
     * @return 保单生效日期
     */
    public Date getPolicyStartDate() {
        return policyStartDate;
    }
    
    /**
     * 设置保单生效日期
     * @param policyStartDate 保单生效日期
     */
    public void setPolicyStartDate(Date policyStartDate) {
        this.policyStartDate = policyStartDate;
    }
    
    /**
     * 获取保单结束日期
     * @return 保单结束日期
     */
    public Date getPolicyEndDate() {
        return policyEndDate;
    }
    
    /**
     * 设置保单结束日期
     * @param policyEndDate 保单结束日期
     */
    public void setPolicyEndDate(Date policyEndDate) {
        this.policyEndDate = policyEndDate;
    }
    
    /**
     * 获取缴费频率
     * @return 缴费频率
     */
    public String getPaymentFrequency() {
        return paymentFrequency;
    }
    
    /**
     * 设置缴费频率
     * @param paymentFrequency 缴费频率
     */
    public void setPaymentFrequency(String paymentFrequency) {
        this.paymentFrequency = paymentFrequency;
    }
    
    /**
     * 获取下次缴费日期
     * @return 下次缴费日期
     */
    public Date getNextPremiumDue() {
        return nextPremiumDue;
    }
    
    /**
     * 设置下次缴费日期
     * @param nextPremiumDue 下次缴费日期
     */
    public void setNextPremiumDue(Date nextPremiumDue) {
        this.nextPremiumDue = nextPremiumDue;
    }
    
    /**
     * 获取记录创建时间
     * @return 记录创建时间
     */
    public Date getCreatedAt() {
        return createdAt;
    }
    
    /**
     * 设置记录创建时间
     * @param createdAt 记录创建时间
     */
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
    
    /**
     * 获取记录更新时间
     * @return 记录更新时间
     */
    public Date getUpdatedAt() {
        return updatedAt;
    }
    
    /**
     * 设置记录更新时间
     * @param updatedAt 记录更新时间
     */
    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
}