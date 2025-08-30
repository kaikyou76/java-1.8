package com.insurance.model;

import java.util.Date;

/**
 * 客户信息模型类
 * 对应数据库中的customers表
 * 用于存储和操作客户的基本信息
 */
public class Customer {
    // 客户ID，主键，自增长
    private int customerId;
    
    // 客户姓名
    private String customerName;
    
    // 客户性别，M表示男性，F表示女性
    private String gender;
    
    // 出生日期
    private Date dateOfBirth;
    
    // 联系电话
    private String phone;
    
    // 电子邮箱
    private String email;
    
    // 地址信息
    private String address;
    
    // 身份证号码
    private String idCard;
    
    // 记录创建时间
    private Date createdAt;
    
    // 记录更新时间
    private Date updatedAt;
    
    // 以下是各个属性的getter和setter方法
    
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
     * 获取客户姓名
     * @return 客户姓名
     */
    public String getCustomerName() {
        return customerName;
    }
    
    /**
     * 设置客户姓名
     * @param customerName 客户姓名
     */
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    /**
     * 获取客户性别
     * @return 客户性别
     */
    public String getGender() {
        return gender;
    }
    
    /**
     * 设置客户性别
     * @param gender 客户性别
     */
    public void setGender(String gender) {
        this.gender = gender;
    }
    
    /**
     * 获取出生日期
     * @return 出生日期
     */
    public Date getDateOfBirth() {
        return dateOfBirth;
    }
    
    /**
     * 设置出生日期
     * @param dateOfBirth 出生日期
     */
    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    /**
     * 获取联系电话
     * @return 联系电话
     */
    public String getPhone() {
        return phone;
    }
    
    /**
     * 设置联系电话
     * @param phone 联系电话
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    /**
     * 获取电子邮箱
     * @return 电子邮箱
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * 设置电子邮箱
     * @param email 电子邮箱
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
    /**
     * 获取地址信息
     * @return 地址信息
     */
    public String getAddress() {
        return address;
    }
    
    /**
     * 设置地址信息
     * @param address 地址信息
     */
    public void setAddress(String address) {
        this.address = address;
    }
    
    /**
     * 获取身份证号码
     * @return 身份证号码
     */
    public String getIdCard() {
        return idCard;
    }
    
    /**
     * 设置身份证号码
     * @param idCard 身份证号码
     */
    public void setIdCard(String idCard) {
        this.idCard = idCard;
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