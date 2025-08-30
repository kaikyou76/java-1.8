-- 保险系统数据库初始化脚本

-- 创建数据库
CREATE DATABASE IF NOT EXISTS insurance_system DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci;

-- 使用数据库
USE insurance_system;

-- 创建客户信息表
CREATE TABLE IF NOT EXISTS customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '客户ID',
    customer_name VARCHAR(100) NOT NULL COMMENT '客户姓名',
    gender ENUM('M', 'F') COMMENT '性别',
    date_of_birth DATE COMMENT '出生日期',
    phone VARCHAR(20) COMMENT '电话',
    email VARCHAR(100) COMMENT '邮箱',
    address TEXT COMMENT '地址',
    id_card VARCHAR(20) UNIQUE COMMENT '身份证号',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT '客户信息表';

-- 创建保险产品表
CREATE TABLE IF NOT EXISTS insurance_products (
    product_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '产品ID',
    product_code VARCHAR(50) UNIQUE NOT NULL COMMENT '产品代码',
    product_name VARCHAR(100) NOT NULL COMMENT '产品名称',
    product_type ENUM('education', 'medical', 'life') COMMENT '产品类型: education-教育保险, medical-医疗保险, life-人寿保险',
    description TEXT COMMENT '产品描述',
    min_age INT COMMENT '最小投保年龄',
    max_age INT COMMENT '最大投保年龄',
    min_coverage DECIMAL(15,2) COMMENT '最低保额',
    max_coverage DECIMAL(15,2) COMMENT '最高保额',
    premium_period INT COMMENT '缴费期限(年)',
    insurance_period INT COMMENT '保险期限(年)',
    status ENUM('active', 'inactive') DEFAULT 'active' COMMENT '状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT '保险产品表';

-- 创建保单表
CREATE TABLE IF NOT EXISTS policies (
    policy_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '保单ID',
    policy_number VARCHAR(50) UNIQUE NOT NULL COMMENT '保单号',
    customer_id INT NOT NULL COMMENT '客户ID',
    product_id INT NOT NULL COMMENT '产品ID',
    policyholder_name VARCHAR(100) COMMENT '投保人姓名',
    insured_name VARCHAR(100) COMMENT '被保险人姓名',
    insured_dob DATE COMMENT '被保险人出生日期',
    coverage_amount DECIMAL(15,2) COMMENT '保额',
    annual_premium DECIMAL(10,2) COMMENT '年保费',
    premium_period INT COMMENT '缴费期限',
    insurance_period INT COMMENT '保险期限',
    policy_status ENUM('active', 'inactive', 'lapsed', 'matured') DEFAULT 'active' COMMENT '保单状态',
    policy_start_date DATE COMMENT '保单生效日期',
    policy_end_date DATE COMMENT '保单结束日期',
    payment_frequency ENUM('monthly', 'quarterly', 'half_yearly', 'yearly') COMMENT '缴费频率',
    next_premium_due DATE COMMENT '下次缴费日期',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT '保单表';

-- 插入示例数据
INSERT INTO customers (customer_name, gender, date_of_birth, phone, email, address, id_card) VALUES
('张三', 'M', '1980-01-01', '13800138001', 'zhangsan@example.com', '北京市朝阳区xxx街道', '110101198001010015'),
('李四', 'F', '1985-05-15', '13800138002', 'lisi@example.com', '上海市浦东新区xxx路', '110101198505150028'),
('王五', 'M', '1978-12-30', '13800138003', 'wangwu@example.com', '广州市天河区xxx大道', '110101197812300012');

INSERT INTO insurance_products (product_code, product_name, product_type, description, min_age, max_age, min_coverage, max_coverage, premium_period, insurance_period) VALUES
('EDU001', '英才教育保险', 'education', '专为孩子教育设计的保险产品', 0, 18, 100000, 1000000, 20, 25),
('MED001', '安心医疗保险', 'medical', '覆盖住院和门诊医疗费用', 0, 65, 50000, 500000, 1, 10),
('LIF001', '终身寿险', 'life', '提供终身保障的人寿保险', 18, 60, 200000, 2000000, 30, 99);

INSERT INTO policies (policy_number, customer_id, product_id, policyholder_name, insured_name, insured_dob, coverage_amount, annual_premium, premium_period, insurance_period, policy_status, policy_start_date, policy_end_date) VALUES
('P20230001', 1, 1, '张三', '张小三', '2010-03-10', 500000, 5000, 20, 25, 'active', '2023-01-01', '2048-01-01'),
('P20230002', 2, 2, '李四', '李四', '1985-05-15', 200000, 2000, 1, 10, 'active', '2023-02-01', '2033-02-01'),
('P20230003', 3, 3, '王五', '王五', '1978-12-30', 1000000, 10000, 30, 99, 'lapsed', '2023-03-01', '2123-03-01');