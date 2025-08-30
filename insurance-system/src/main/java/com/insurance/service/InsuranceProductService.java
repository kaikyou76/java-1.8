package com.insurance.service;

import com.insurance.model.InsuranceProduct;
import java.util.List;

/**
 * 保险产品服务接口
 * 定义了处理保险产品相关业务逻辑的方法
 */
public interface InsuranceProductService {
    /**
     * 添加新保险产品
     * @param product 保险产品对象
     * @return 添加成功返回true，否则返回false
     */
    boolean addProduct(InsuranceProduct product);
    
    /**
     * 更新保险产品信息
     * @param product 保险产品对象
     * @return 更新成功返回true，否则返回false
     */
    boolean updateProduct(InsuranceProduct product);
    
    /**
     * 删除保险产品信息
     * @param productId 产品ID
     * @return 删除成功返回true，否则返回false
     */
    boolean deleteProduct(int productId);
    
    /**
     * 根据产品ID获取保险产品信息
     * @param productId 产品ID
     * @return 保险产品对象，如果未找到返回null
     */
    InsuranceProduct getProductById(int productId);
    
    /**
     * 根据产品代码获取保险产品信息
     * @param productCode 产品代码
     * @return 保险产品对象，如果未找到返回null
     */
    InsuranceProduct getProductByCode(String productCode);
    
    /**
     * 根据产品名称搜索保险产品
     * @param productName 产品名称
     * @return 保险产品对象列表
     */
    List<InsuranceProduct> searchProductsByName(String productName);
    
    /**
     * 根据产品类型获取保险产品
     * @param productType 产品类型
     * @return 保险产品对象列表
     */
    List<InsuranceProduct> getProductsByType(String productType);
    
    /**
     * 获取所有有效的保险产品
     * @return 保险产品对象列表
     */
    List<InsuranceProduct> getAllActiveProducts();
    
    /**
     * 获取所有保险产品
     * @return 保险产品对象列表
     */
    List<InsuranceProduct> getAllProducts();
    
    /**
     * 验证保险产品信息是否完整有效
     * @param product 保险产品对象
     * @return 验证通过返回true，否则返回false
     */
    boolean validateProduct(InsuranceProduct product);
}