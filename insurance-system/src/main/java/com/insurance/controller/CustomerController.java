package com.insurance.controller;

import com.insurance.model.Customer;
import com.insurance.service.CustomerService;
import java.util.List;

/**
 * 客户控制器类
 * 处理与客户相关的HTTP请求
 * 这是MVC架构中的控制器层，负责接收请求、调用服务层处理业务逻辑、返回响应
 */
public class CustomerController {
    // 注入客户服务实例，用于处理客户相关业务逻辑
    private CustomerService customerService;
    
    /**
     * 构造函数，初始化CustomerController
     * @param customerService 客户服务实例
     */
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    
    /**
     * 处理创建客户请求
     * @param customer 客户对象
     * @return 创建成功返回true，否则返回false
     */
    public boolean handleCreateCustomer(Customer customer) {
        // 验证客户信息
        if (!customerService.validateCustomer(customer)) {
            return false;
        }
        
        // 调用服务层添加客户
        return customerService.addCustomer(customer);
    }
    
    /**
     * 处理更新客户信息请求
     * @param customer 客户对象
     * @return 更新成功返回true，否则返回false
     */
    public boolean handleUpdateCustomer(Customer customer) {
        // 验证客户信息
        if (!customerService.validateCustomer(customer)) {
            return false;
        }
        
        // 调用服务层更新客户信息
        return customerService.updateCustomer(customer);
    }
    
    /**
     * 处理删除客户请求
     * @param customerId 客户ID
     * @return 删除成功返回true，否则返回false
     */
    public boolean handleDeleteCustomer(int customerId) {
        // 调用服务层删除客户
        return customerService.deleteCustomer(customerId);
    }
    
    /**
     * 处理根据ID获取客户信息请求
     * @param customerId 客户ID
     * @return 客户对象，如果未找到返回null
     */
    public Customer handleGetCustomerById(int customerId) {
        // 调用服务层获取客户信息
        return customerService.getCustomerById(customerId);
    }
    
    /**
     * 处理根据姓名搜索客户请求
     * @param customerName 客户姓名
     * @return 客户对象列表
     */
    public List<Customer> handleSearchCustomersByName(String customerName) {
        // 调用服务层搜索客户
        return customerService.searchCustomersByName(customerName);
    }
    
    /**
     * 处理获取所有客户请求
     * @return 客户对象列表
     */
    public List<Customer> handleGetAllCustomers() {
        // 调用服务层获取所有客户
        return customerService.getAllCustomers();
    }
}