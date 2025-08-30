package com.insurance.service;

import com.insurance.model.Customer;
import java.util.List;

/**
 * 客户服务接口
 * 定义了处理客户相关业务逻辑的方法
 */
public interface CustomerService {
    /**
     * 添加新客户
     * @param customer 客户对象
     * @return 添加成功返回true，否则返回false
     */
    boolean addCustomer(Customer customer);
    
    /**
     * 更新客户信息
     * @param customer 客户对象
     * @return 更新成功返回true，否则返回false
     */
    boolean updateCustomer(Customer customer);
    
    /**
     * 删除客户信息
     * @param customerId 客户ID
     * @return 删除成功返回true，否则返回false
     */
    boolean deleteCustomer(int customerId);
    
    /**
     * 根据客户ID获取客户信息
     * @param customerId 客户ID
     * @return 客户对象，如果未找到返回null
     */
    Customer getCustomerById(int customerId);
    
    /**
     * 根据客户姓名搜索客户
     * @param customerName 客户姓名
     * @return 客户对象列表
     */
    List<Customer> searchCustomersByName(String customerName);
    
    /**
     * 获取所有客户信息
     * @return 客户对象列表
     */
    List<Customer> getAllCustomers();
    
    /**
     * 验证客户信息是否完整有效
     * @param customer 客户对象
     * @return 验证通过返回true，否则返回false
     */
    boolean validateCustomer(Customer customer);
}