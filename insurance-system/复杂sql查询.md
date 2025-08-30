是的，老旧保险系统确实经常涉及复杂SQL查询。让我为您展示一些典型的复杂SQL查询示例，这些在保险系统中非常常见。



```toolCall::edit_file::call_e5eab37ffecd4b18b2245456::INIT
```

是的，老旧保险系统确实包含大量复杂的SQL查询。让我为您展示一些在实际保险系统中常见的复杂SQL查询示例。

在保险系统中，复杂SQL查询通常涉及以下几个方面：

## 1. 复杂的多表关联查询

```sql
-- 保单综合信息查询（涉及客户、产品、代理人等多张表）
SELECT 
    p.policy_id,
    p.policy_number,
    c.customer_name AS policyholder_name,
    ip.product_name,
    p.coverage_amount,
    p.annual_premium,
    p.policy_status,
    a.agent_name,
    -- 计算已缴保费总额
    (SELECT COALESCE(SUM(pp.premium_amount), 0) 
     FROM policy_premiums pp 
     WHERE pp.policy_id = p.policy_id AND pp.status = 'paid') AS total_paid_premiums
FROM policies p
INNER JOIN customers c ON p.customer_id = c.customer_id
INNER JOIN insurance_products ip ON p.product_id = ip.product_id
LEFT JOIN policy_agents pa ON p.policy_id = pa.policy_id
LEFT JOIN agents a ON pa.agent_id = a.agent_id
WHERE p.policy_status = 'active'
ORDER BY p.policy_start_date DESC;
```

## 2. 复杂的统计和聚合查询

```sql
-- 年度保费收入统计报表
SELECT 
    YEAR(p.policy_start_date) AS policy_year,
    ip.product_type,
    COUNT(p.policy_id) AS policy_count,
    SUM(p.annual_premium) AS total_premium,
    AVG(p.annual_premium) AS avg_premium,
    SUM(CASE WHEN QUARTER(p.policy_start_date) = 1 THEN p.annual_premium ELSE 0 END) AS q1_premium,
    SUM(CASE WHEN QUARTER(p.policy_start_date) = 2 THEN p.annual_premium ELSE 0 END) AS q2_premium,
    SUM(CASE WHEN QUARTER(p.policy_start_date) = 3 THEN p.annual_premium ELSE 0 END) AS q3_premium,
    SUM(CASE WHEN QUARTER(p.policy_start_date) = 4 THEN p.annual_premium ELSE 0 END) AS q4_premium
FROM policies p
INNER JOIN insurance_products ip ON p.product_id = ip.product_id
WHERE p.policy_start_date >= DATE_SUB(CURDATE(), INTERVAL 5 YEAR)
GROUP BY YEAR(p.policy_start_date), ip.product_type
ORDER BY policy_year DESC;
```

## 3. 子查询和条件计算

```sql
-- 客户价值分析查询
SELECT 
    c.customer_id,
    c.customer_name,
    COUNT(p.policy_id) AS total_policies,
    SUM(p.annual_premium) AS total_annual_premium,
    -- 客户生命周期价值估算
    SUM(p.annual_premium * 5) AS customer_ltv,
    -- 给付记录统计
    (SELECT COUNT(*) FROM insurance_claims ic 
     INNER JOIN policies ip2 ON ic.policy_id = ip2.policy_id
     WHERE ip2.customer_id = c.customer_id) AS total_claims
FROM customers c
LEFT JOIN policies p ON c.customer_id = p.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING total_policies > 0
ORDER BY total_annual_premium DESC;
```

## 4. 窗口函数和排名查询

```sql
-- 代理人业绩排名查询
SELECT 
    a.agent_id,
    a.agent_name,
    COUNT(p.policy_id) AS policy_count,
    SUM(p.annual_premium) AS total_premium,
    SUM(p.annual_premium * pa.commission_rate) AS total_commission,
    -- 代理人业绩排名
    RANK() OVER (ORDER BY SUM(p.annual_premium) DESC) AS premium_rank
FROM agents a
INNER JOIN policy_agents pa ON a.agent_id = pa.agent_id
INNER JOIN policies p ON pa.policy_id = p.policy_id
WHERE p.policy_start_date >= DATE_SUB(CURDATE(), INTERVAL 1 YEAR)
GROUP BY a.agent_id, a.agent_name
ORDER BY total_premium DESC;
```

这些复杂SQL查询在老旧保险系统中非常常见，通常直接嵌入在JSP页面或Servlet中。由于当时没有ORM框架，开发人员需要手写这些复杂的SQL语句来满足各种业务报表和分析需求。

在维护这类系统时，理解这些复杂查询的逻辑和性能优化是非常重要的技能。