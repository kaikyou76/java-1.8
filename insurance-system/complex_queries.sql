-- 复杂保险系统SQL查询示例
-- 这些查询在老旧保险系统中非常常见，通常直接嵌入在JSP或Servlet中

-- 1. 复杂的保单统计查询（带多个连接和条件）
SELECT 
    p.policy_id,
    p.policy_number,
    c.customer_name AS policyholder_name,
    c.gender AS policyholder_gender,
    ip.product_name,
    ip.product_type,
    p.coverage_amount,
    p.annual_premium,
    p.policy_status,
    p.policy_start_date,
    p.policy_end_date,
    -- 计算保单年龄（年）
    TIMESTAMPDIFF(YEAR, p.policy_start_date, CURDATE()) AS policy_age,
    -- 计算客户年龄
    TIMESTAMPDIFF(YEAR, c.date_of_birth, CURDATE()) AS customer_age,
    -- 计算已缴保费总额
    (SELECT COALESCE(SUM(pp.premium_amount), 0) 
     FROM policy_premiums pp 
     WHERE pp.policy_id = p.policy_id AND pp.status = 'paid') AS total_paid_premiums,
    -- 计算待缴保费
    (SELECT COALESCE(SUM(pp.premium_amount), 0) 
     FROM policy_premiums pp 
     WHERE pp.policy_id = p.policy_id AND pp.status = 'pending') AS pending_premiums,
    -- 计算给付总额
    (SELECT COALESCE(SUM(ic.approved_amount), 0) 
     FROM insurance_claims ic 
     WHERE ic.policy_id = p.policy_id AND ic.claim_status = 'approved') AS total_claims
FROM policies p
INNER JOIN customers c ON p.customer_id = c.customer_id
INNER JOIN insurance_products ip ON p.product_id = ip.product_id
LEFT JOIN agents a ON p.agent_id = a.agent_id
WHERE 1=1
    -- 根据保单状态筛选
    AND p.policy_status IN ('active', 'lapsed')
    -- 根据产品类型筛选
    AND ip.product_type IN ('education', 'life')
    -- 根据保单起始日期范围筛选
    AND p.policy_start_date BETWEEN '2020-01-01' AND '2023-12-31'
    -- 根据客户年龄范围筛选
    AND TIMESTAMPDIFF(YEAR, c.date_of_birth, CURDATE()) BETWEEN 25 AND 60
ORDER BY p.policy_start_date DESC, p.annual_premium DESC
LIMIT 0, 50;

-- 2. 复杂的统计报表查询（年度保费收入统计）
SELECT 
    YEAR(p.policy_start_date) AS policy_year,
    ip.product_type,
    COUNT(p.policy_id) AS policy_count,
    SUM(p.annual_premium) AS total_premium,
    AVG(p.annual_premium) AS avg_premium,
    -- 按季度统计
    SUM(CASE WHEN QUARTER(p.policy_start_date) = 1 THEN p.annual_premium ELSE 0 END) AS q1_premium,
    SUM(CASE WHEN QUARTER(p.policy_start_date) = 2 THEN p.annual_premium ELSE 0 END) AS q2_premium,
    SUM(CASE WHEN QUARTER(p.policy_start_date) = 3 THEN p.annual_premium ELSE 0 END) AS q3_premium,
    SUM(CASE WHEN QUARTER(p.policy_start_date) = 4 THEN p.annual_premium ELSE 0 END) AS q4_premium,
    -- 按性别统计
    SUM(CASE WHEN c.gender = 'M' THEN p.annual_premium ELSE 0 END) AS male_premium,
    SUM(CASE WHEN c.gender = 'F' THEN p.annual_premium ELSE 0 END) AS female_premium
FROM policies p
INNER JOIN customers c ON p.customer_id = c.customer_id
INNER JOIN insurance_products ip ON p.product_id = ip.product_id
WHERE p.policy_start_date >= DATE_SUB(CURDATE(), INTERVAL 5 YEAR)
    AND p.policy_status = 'active'
GROUP BY YEAR(p.policy_start_date), ip.product_type
ORDER BY policy_year DESC, total_premium DESC;

-- 3. 复杂的客户价值分析查询
SELECT 
    c.customer_id,
    c.customer_name,
    c.gender,
    TIMESTAMPDIFF(YEAR, c.date_of_birth, CURDATE()) AS age,
    COUNT(p.policy_id) AS total_policies,
    SUM(p.coverage_amount) AS total_coverage,
    SUM(p.annual_premium) AS total_annual_premium,
    -- 客户生命周期价值估算（假设5年平均保费）
    SUM(p.annual_premium * 5) AS customer_ltv,
    -- 客户首次投保日期
    MIN(p.policy_start_date) AS first_policy_date,
    -- 客户最近投保日期
    MAX(p.policy_start_date) AS latest_policy_date,
    -- 客户投保年限
    TIMESTAMPDIFF(YEAR, MIN(p.policy_start_date), CURDATE()) AS customer_tenure_years,
    -- 客户状态（基于最近投保时间）
    CASE 
        WHEN MAX(p.policy_start_date) >= DATE_SUB(CURDATE(), INTERVAL 1 YEAR) THEN '活跃客户'
        WHEN MAX(p.policy_start_date) >= DATE_SUB(CURDATE(), INTERVAL 3 YEAR) THEN '一般客户'
        ELSE '流失客户'
    END AS customer_status,
    -- 给付记录统计
    (SELECT COUNT(*) FROM insurance_claims ic 
     INNER JOIN policies ip2 ON ic.policy_id = ip2.policy_id
     WHERE ip2.customer_id = c.customer_id) AS total_claims,
    -- 代理人信息
    GROUP_CONCAT(DISTINCT a.agent_name) AS agents
FROM customers c
LEFT JOIN policies p ON c.customer_id = p.customer_id
LEFT JOIN policy_agents pa ON p.policy_id = pa.policy_id
LEFT JOIN agents a ON pa.agent_id = a.agent_id
WHERE c.created_at >= DATE_SUB(CURDATE(), INTERVAL 10 YEAR)
GROUP BY c.customer_id, c.customer_name, c.gender, c.date_of_birth
HAVING total_policies > 0
ORDER BY total_annual_premium DESC, total_policies DESC
LIMIT 100;

-- 4. 复杂的产品表现分析查询
SELECT 
    ip.product_id,
    ip.product_code,
    ip.product_name,
    ip.product_type,
    COUNT(p.policy_id) AS policy_count,
    COUNT(DISTINCT p.customer_id) AS customer_count,
    SUM(p.coverage_amount) AS total_coverage,
    SUM(p.annual_premium) AS total_premium,
    AVG(p.coverage_amount) AS avg_coverage,
    AVG(p.annual_premium) AS avg_premium,
    -- 产品年限统计
    MIN(p.policy_start_date) AS first_policy_date,
    MAX(p.policy_start_date) AS latest_policy_date,
    -- 产品续保率（简化计算）
    (COUNT(CASE WHEN TIMESTAMPDIFF(YEAR, p.policy_start_date, p.policy_end_date) >= ip.insurance_period * 0.8 THEN 1 END) 
     / COUNT(p.policy_id) * 100) AS renewal_rate_percent,
    -- 产品赔付率
    (SELECT COALESCE(SUM(ic.approved_amount), 0) 
     FROM insurance_claims ic 
     INNER JOIN policies ip2 ON ic.policy_id = ip2.policy_id
     WHERE ip2.product_id = ip.product_id) 
    / NULLIF(SUM(p.annual_premium * TIMESTAMPDIFF(YEAR, p.policy_start_date, COALESCE(p.policy_end_date, CURDATE()))), 0) 
    * 100 AS claim_ratio_percent,
    -- 代理人销售统计
    COUNT(DISTINCT pa.agent_id) AS agent_count
FROM insurance_products ip
LEFT JOIN policies p ON ip.product_id = p.product_id
LEFT JOIN policy_agents pa ON p.policy_id = pa.policy_id
WHERE ip.created_at >= DATE_SUB(CURDATE(), INTERVAL 5 YEAR)
    AND ip.status = 'active'
GROUP BY ip.product_id, ip.product_code, ip.product_name, ip.product_type
ORDER BY total_premium DESC, policy_count DESC;

-- 5. 复杂的代理人业绩查询
SELECT 
    a.agent_id,
    a.agent_code,
    a.agent_name,
    a.agency_name,
    COUNT(p.policy_id) AS policy_count,
    COUNT(DISTINCT p.customer_id) AS customer_count,
    SUM(p.annual_premium) AS total_premium,
    SUM(p.annual_premium * pa.commission_rate) AS total_commission,
    AVG(p.annual_premium) AS avg_premium,
    -- 代理人业绩排名
    RANK() OVER (ORDER BY SUM(p.annual_premium) DESC) AS premium_rank,
    -- 各产品类型销售统计
    SUM(CASE WHEN ip.product_type = 'education' THEN p.annual_premium ELSE 0 END) AS education_premium,
    SUM(CASE WHEN ip.product_type = 'medical' THEN p.annual_premium ELSE 0 END) AS medical_premium,
    SUM(CASE WHEN ip.product_type = 'life' THEN p.annual_premium ELSE 0 END) AS life_premium,
    -- 客户平均年龄
    AVG(TIMESTAMPDIFF(YEAR, c.date_of_birth, CURDATE())) AS avg_customer_age,
    -- 最大单笔保单金额
    MAX(p.annual_premium) AS max_premium,
    -- 平均佣金比例
    AVG(pa.commission_rate) * 100 AS avg_commission_rate_percent
FROM agents a
INNER JOIN policy_agents pa ON a.agent_id = pa.agent_id
INNER JOIN policies p ON pa.policy_id = p.policy_id
INNER JOIN customers c ON p.customer_id = c.customer_id
INNER JOIN insurance_products ip ON p.product_id = ip.product_id
WHERE p.policy_start_date >= DATE_SUB(CURDATE(), INTERVAL 1 YEAR)
    AND a.status = 'active'
GROUP BY a.agent_id, a.agent_code, a.agent_name, a.agency_name
ORDER BY total_premium DESC;