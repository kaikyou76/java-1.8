package com.insurance.model;

import java.util.Date;

/**
 * 保险产品模型类
 * 对应数据库中的insurance_products表
 * 用于存储和操作保险产品的基本信息
 */
public class InsuranceProduct {
    // 产品ID，主键，自增长
    private int productId;
    
    // 产品代码，唯一标识一个保险产品
    private String productCode;
    
    // 产品名称
    private String productName;
    
    // 产品类型，education-教育保险, medical-医疗保险, life-人寿保险
    private String productType;
    
    // 产品描述信息
    private String description;
    
    // 最小投保年龄
    private Integer minAge;
    
    // 最大投保年龄
    private Integer maxAge;
    
    // 最低保额
    private Double minCoverage;
    
    // 最高保额
    private Double maxCoverage;
    
    // 缴费期限(年)
    private Integer premiumPeriod;
    
    // 保险期限(年)
    private Integer insurancePeriod;
    
    // 产品状态，active-有效, inactive-无效
    private String status;
    
    // 记录创建时间
    private Date createdAt;
    
    // 记录更新时间
    private Date updatedAt;
    
    // 以下是各个属性的getter和setter方法
    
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
     * 获取产品代码
     * @return 产品代码
     */
    public String getProductCode() {
        return productCode;
    }
    
    /**
     * 设置产品代码
     * @param productCode 产品代码
     */
    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }
    
    /**
     * 获取产品名称
     * @return 产品名称
     */
    public String getProductName() {
        return productName;
    }
    
    /**
     * 设置产品名称
     * @param productName 产品名称
     */
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    /**
     * 获取产品类型
     * @return 产品类型
     */
    public String getProductType() {
        return productType;
    }
    
    /**
     * 设置产品类型
     * @param productType 产品类型
     */
    public void setProductType(String productType) {
        this.productType = productType;
    }
    
    /**
     * 获取产品描述
     * @return 产品描述
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * 设置产品描述
     * @param description 产品描述
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * 获取最小投保年龄
     * @return 最小投保年龄
     */
    public Integer getMinAge() {
        return minAge;
    }
    
    /**
     * 设置最小投保年龄
     * @param minAge 最小投保年龄
     */
    public void setMinAge(Integer minAge) {
        this.minAge = minAge;
    }
    
    /**
     * 获取最大投保年龄
     * @return 最大投保年龄
     */
    public Integer getMaxAge() {
        return maxAge;
    }
    
    /**
     * 设置最大投保年龄
     * @param maxAge 最大投保年龄
     */
    public void setMaxAge(Integer maxAge) {
        this.maxAge = maxAge;
    }
    
    /**
     * 获取最低保额
     * @return 最低保额
     */
    public Double getMinCoverage() {
        return minCoverage;
    }
    
    /**
     * 设置最低保额
     * @param minCoverage 最低保额
     */
    public void setMinCoverage(Double minCoverage) {
        this.minCoverage = minCoverage;
    }
    
    /**
     * 获取最高保额
     * @return 最高保额
     */
    public Double getMaxCoverage() {
        return maxCoverage;
    }
    
    /**
     * 设置最高保额
     * @param maxCoverage 最高保额
     */
    public void setMaxCoverage(Double maxCoverage) {
        this.maxCoverage = maxCoverage;
    }
    
    /**
     * 获取缴费期限
     * @return 缴费期限(年)
     */
    public Integer getPremiumPeriod() {
        return premiumPeriod;
    }
    
    /**
     * 设置缴费期限
     * @param premiumPeriod 缴费期限(年)
     */
    public void setPremiumPeriod(Integer premiumPeriod) {
        this.premiumPeriod = premiumPeriod;
    }
    
    /**
     * 获取保险期限
     * @return 保险期限(年)
     */
    public Integer getInsurancePeriod() {
        return insurancePeriod;
    }
    
    /**
     * 设置保险期限
     * @param insurancePeriod 保险期限(年)
     */
    public void setInsurancePeriod(Integer insurancePeriod) {
        this.insurancePeriod = insurancePeriod;
    }
    
    /**
     * 获取产品状态
     * @return 产品状态
     */
    public String getStatus() {
        return status;
    }
    
    /**
     * 设置产品状态
     * @param status 产品状态
     */
    public void setStatus(String status) {
        this.status = status;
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