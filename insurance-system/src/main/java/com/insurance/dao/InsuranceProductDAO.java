package com.insurance.dao;

import com.insurance.model.InsuranceProduct;
import java.util.List;

/**
 * 保险产品数据访问接口
 * 定义了对保险产品信息进行增删改查操作的方法
 */
public interface InsuranceProductDAO {
    /**
     * 插入新的保险产品信息
     * @param product 保险产品对象
     * @return 插入成功返回true，否则返回false
     */
    boolean insertProduct(InsuranceProduct product);
    
    /**
     * 根据产品ID更新保险产品信息
     * @param product 保险产品对象
     * @return 更新成功返回true，否则返回false
     */
    boolean updateProduct(InsuranceProduct product);
    
    /**
     * 根据产品ID删除保险产品信息
     * @param productId 产品ID
     * @return 删除成功返回true，否则返回false
     */
    boolean deleteProduct(int productId);
    
    /**
     * 根据产品ID查询保险产品信息
     * @param productId 产品ID
     * @return 保险产品对象，如果未找到返回null
     */
    InsuranceProduct getProductById(int productId);
    
    /**
     * 根据产品代码查询保险产品信息
     * @param productCode 产品代码
     * @return 保险产品对象，如果未找到返回null
     */
    InsuranceProduct getProductByCode(String productCode);
    
    /**
     * 根据产品名称查询保险产品信息
     * @param productName 产品名称
     * @return 保险产品对象列表
     */
    List<InsuranceProduct> getProductsByName(String productName);
    
    /**
     * 根据产品类型查询保险产品信息
     * @param productType 产品类型
     * @return 保险产品对象列表
     */
    List<InsuranceProduct> getProductsByType(String productType);
    
    /**
     * 获取所有有效的保险产品信息
     * @return 保险产品对象列表
     */
    List<InsuranceProduct> getAllActiveProducts();
    
    /**
     * 获取所有保险产品信息
     * @return 保险产品对象列表
     */
    List<InsuranceProduct> getAllProducts();
}