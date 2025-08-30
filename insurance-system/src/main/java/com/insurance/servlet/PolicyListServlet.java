package com.insurance.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.insurance.util.DBUtil;
import com.insurance.util.VelocityUtil;

/**
 * 保单列表处理Servlet
 * 这是老旧保险系统中典型的Servlet，用于处理保单列表页面的请求
 */
public class PolicyListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    // 每页显示的记录数
    private static final int PAGE_SIZE = 10;
    
    /**
     * 处理GET请求
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        processRequest(request, response);
    }
    
    /**
     * 处理POST请求
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        processRequest(request, response);
    }
    
    /**
     * 处理请求的通用方法
     */
    private void processRequest(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 获取请求参数
        String policyNumber = request.getParameter("policyNumber");
        String customerName = request.getParameter("customerName");
        String pageStr = request.getParameter("page");
        
        // 当前页码，默认为第1页
        int currentPage = 1;
        if (pageStr != null && !pageStr.trim().isEmpty()) {
            try {
                currentPage = Integer.parseInt(pageStr);
            } catch (NumberFormatException e) {
                currentPage = 1;
            }
        }
        
        // 数据库连接和查询相关变量
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            // 获取数据库连接
            conn = DBUtil.getConnection();
            
            // 构造查询条件
            StringBuilder sql = new StringBuilder();
            sql.append("SELECT p.policy_id, p.policy_number, p.policyholder_name, ");
            sql.append("ip.product_name, p.coverage_amount, p.annual_premium, p.policy_status ");
            sql.append("FROM policies p ");
            sql.append("LEFT JOIN insurance_products ip ON p.product_id = ip.product_id ");
            sql.append("WHERE 1=1 ");
            
            // 添加查询条件
            List<Object> params = new ArrayList<Object>();
            if (policyNumber != null && !policyNumber.trim().isEmpty()) {
                sql.append("AND p.policy_number LIKE ? ");
                params.add("%" + policyNumber.trim() + "%");
            }
            
            if (customerName != null && !customerName.trim().isEmpty()) {
                sql.append("AND p.policyholder_name LIKE ? ");
                params.add("%" + customerName.trim() + "%");
            }
            
            // 获取总记录数
            String countSql = "SELECT COUNT(*) as total FROM (" + sql.toString() + ") as t";
            PreparedStatement countStmt = conn.prepareStatement(countSql);
            for (int i = 0; i < params.size(); i++) {
                countStmt.setObject(i + 1, params.get(i));
            }
            
            ResultSet countRs = countStmt.executeQuery();
            int totalRecords = 0;
            if (countRs.next()) {
                totalRecords = countRs.getInt("total");
            }
            countRs.close();
            countStmt.close();
            
            // 计算分页信息
            int totalPages = (totalRecords + PAGE_SIZE - 1) / PAGE_SIZE;
            if (currentPage > totalPages && totalPages > 0) {
                currentPage = totalPages;
            }
            
            int offset = (currentPage - 1) * PAGE_SIZE;
            
            // 添加分页和排序
            sql.append("ORDER BY p.policy_id DESC ");
            sql.append("LIMIT ?, ?");
            params.add(offset);
            params.add(PAGE_SIZE);
            
            // 执行查询
            pstmt = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }
            
            rs = pstmt.executeQuery();
            
            // 将结果转换为List
            List<Map<String, Object>> policies = new ArrayList<Map<String, Object>>();
            while (rs.next()) {
                Map<String, Object> policy = new HashMap<String, Object>();
                policy.put("policyId", rs.getInt("policy_id"));
                policy.put("policyNumber", rs.getString("policy_number"));
                policy.put("policyholderName", rs.getString("policyholder_name"));
                policy.put("productName", rs.getString("product_name"));
                policy.put("coverageAmount", rs.getDouble("coverage_amount"));
                policy.put("annualPremium", rs.getDouble("annual_premium"));
                policy.put("policyStatus", rs.getString("policy_status"));
                policies.add(policy);
            }
            
            // 将数据设置到request中
            request.setAttribute("policies", policies);
            request.setAttribute("policyNumber", policyNumber);
            request.setAttribute("customerName", customerName);
            request.setAttribute("currentPage", currentPage);
            request.setAttribute("totalRecords", totalRecords);
            request.setAttribute("totalPages", totalPages);
            
            // 生成页码列表
            List<Integer> pageList = generatePageList(currentPage, totalPages);
            request.setAttribute("pageList", pageList);
            
            // 计算上一页和下一页
            request.setAttribute("prevPage", currentPage > 1 ? currentPage - 1 : 1);
            request.setAttribute("nextPage", currentPage < totalPages ? currentPage + 1 : totalPages);
            
            // 使用Velocity模板渲染页面
            VelocityUtil.render(request, response, "policy_list.vm");
            
        } catch (Exception e) {
            throw new ServletException("查询保单列表时发生错误", e);
        } finally {
            // 关闭数据库资源
            DBUtil.closeResultSet(rs);
            DBUtil.closeStatement(pstmt);
            DBUtil.closeConnection(conn);
        }
    }
    
    /**
     * 生成页码列表
     * @param currentPage 当前页
     * @param totalPages 总页数
     * @return 页码列表
     */
    private List<Integer> generatePageList(int currentPage, int totalPages) {
        List<Integer> pageList = new ArrayList<Integer>();
        
        // 显示前后各5页的页码
        int startPage = Math.max(1, currentPage - 5);
        int endPage = Math.min(totalPages, currentPage + 5);
        
        for (int i = startPage; i <= endPage; i++) {
            pageList.add(i);
        }
        
        return pageList;
    }
}