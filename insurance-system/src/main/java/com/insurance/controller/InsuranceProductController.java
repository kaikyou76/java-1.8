package com.insurance.controller;

import com.insurance.model.InsuranceProduct;
import com.insurance.service.InsuranceProductService;
import java.util.List;

/**
 * 保险产品控制器类
 * 处理与保险产品相关的HTTP请求
 * 这是MVC架构中的控制器层，负责接收请求、调用服务层处理业务逻辑、返回响应
 */
public class InsuranceProductController {
    // 注入保险产品服务实例，用于处理保险产品相关业务逻辑
    private InsuranceProductService productService;
    
    /**
     * 构造函数，初始化InsuranceProductController
     * @param productService 保险产品服务实例
     */
    public InsuranceProductController(InsuranceProductService productService) {
        this.productService = productService;
    }
    
    /**
     * 处理创建保险产品请求
     * @param product 保险产品对象
     * @return 创建成功返回true，否则返回false
     */
    public boolean handleCreateProduct(InsuranceProduct product) {
        // 验证保险产品信息
        if (!productService.validateProduct(product)) {
            return false;
        }
        
        // 调用服务层添加保险产品
        return productService.addProduct(product);
    }
    
    /**
     * 处理更新保险产品信息请求
     * @param product 保险产品对象
     * @return 更新成功返回true，否则返回false
     */
    public boolean handleUpdateProduct(InsuranceProduct product) {
        // 验证保险产品信息
        if (!productService.validateProduct(product)) {
            return false;
        }
        
        // 调用服务层更新保险产品信息
        return productService.updateProduct(product);
    }
    
    /**
     * 处理删除保险产品请求
     * @param productId 产品ID
     * @return 删除成功返回true，否则返回false
     */
    public boolean handleDeleteProduct(int productId) {
        // 调用服务层删除保险产品
        return productService.deleteProduct(productId);
    }
    
    /**
     * 处理根据ID获取保险产品信息请求
     * @param productId 产品ID
     * @return 保险产品对象，如果未找到返回null
     */
    public InsuranceProduct handleGetProductById(int productId) {
        // 调用服务层获取保险产品信息
        return productService.getProductById(productId);
    }
    
    /**
     * 处理根据产品代码获取保险产品信息请求
     * @param productCode 产品代码
     * @return 保险产品对象，如果未找到返回null
     */
    public InsuranceProduct handleGetProductByCode(String productCode) {
        // 调用服务层获取保险产品信息
        return productService.getProductByCode(productCode);
    }
    
    /**
     * 处理根据名称搜索保险产品请求
     * @param productName 产品名称
     * @return 保险产品对象列表
     */
    public List<InsuranceProduct> handleSearchProductsByName(String productName) {
        // 调用服务层搜索保险产品
        return productService.searchProductsByName(productName);
    }
    
    /**
     * 处理获取所有有效保险产品请求
     * @return 保险产品对象列表
     */
    public List<InsuranceProduct> handleGetAllActiveProducts() {
        // 调用服务层获取所有有效保险产品
        return productService.getAllActiveProducts();
    }
    
    /**
     * 处理获取所有保险产品请求
     * @return 保险产品对象列表
     */
    public List<InsuranceProduct> handleGetAllProducts() {
        // 调用服务层获取所有保险产品
        return productService.getAllProducts();
    }
}