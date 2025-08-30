package com.insurance.dao;

import com.insurance.model.Customer;
import java.util.List;

/**
 * 客户数据访问接口
 * 定义了对客户信息进行增删改查操作的方法
 */
public interface CustomerDAO {
    /**
     * 插入新的客户信息
     * @param customer 客户对象
     * @return 插入成功返回true，否则返回false
     */
    boolean insertCustomer(Customer customer);
    
    /**
     * 根据客户ID更新客户信息
     * @param customer 客户对象
     * @return 更新成功返回true，否则返回false
     */
    boolean updateCustomer(Customer customer);
    
    /**
     * 根据客户ID删除客户信息
     * @param customerId 客户ID
     * @return 删除成功返回true，否则返回false
     */
    boolean deleteCustomer(int customerId);
    
    /**
     * 根据客户ID查询客户信息
     * @param customerId 客户ID
     * @return 客户对象，如果未找到返回null
     */
    Customer getCustomerById(int customerId);
    
    /**
     * 根据客户姓名查询客户信息
     * @param customerName 客户姓名
     * @return 客户对象列表
     */
    List<Customer> getCustomersByName(String customerName);
    
    /**
     * 获取所有客户信息
     * @return 客户对象列表
     */
    List<Customer> getAllCustomers();
}