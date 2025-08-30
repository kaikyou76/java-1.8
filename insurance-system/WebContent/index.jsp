<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<%
    // 检查用户是否已登录
    Object user = session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>保险管理系统</title>
    <style>
        body {
            font-family: "Microsoft YaHei", Arial, sans-serif;
            margin: 0;
            padding: 0;
            background-color: #f5f5f5;
        }
        
        .header {
            background-color: #2c3e50;
            color: white;
            padding: 15px 20px;
            overflow: hidden;
        }
        
        .header h1 {
            float: left;
            margin: 0;
        }
        
        .user-info {
            float: right;
            line-height: 30px;
        }
        
        .user-info a {
            color: #ecf0f1;
            text-decoration: none;
        }
        
        .container {
            display: flex;
            min-height: calc(100vh - 100px);
        }
        
        .sidebar {
            width: 200px;
            background-color: #34495e;
            color: white;
        }
        
        .sidebar ul {
            list-style-type: none;
            padding: 0;
            margin: 0;
        }
        
        .sidebar li a {
            display: block;
            padding: 15px 20px;
            color: #ecf0f1;
            text-decoration: none;
            border-bottom: 1px solid #2c3e50;
        }
        
        .sidebar li a:hover,
        .sidebar li a.active {
            background-color: #2c3e50;
        }
        
        .main-content {
            flex: 1;
            padding: 20px;
        }
        
        .welcome {
            background-color: white;
            padding: 30px;
            border-radius: 5px;
            box-shadow: 0 1px 3px rgba(0,0,0,0.1);
        }
        
        .welcome h2 {
            color: #2c3e50;
            margin-top: 0;
        }
        
        .stats {
            display: flex;
            margin-top: 20px;
        }
        
        .stat-box {
            flex: 1;
            background-color: #ecf0f1;
            padding: 20px;
            margin-right: 20px;
            text-align: center;
            border-radius: 5px;
        }
        
        .stat-box:last-child {
            margin-right: 0;
        }
        
        .stat-number {
            font-size: 2em;
            font-weight: bold;
            color: #2980b9;
        }
        
        .footer {
            background-color: #ecf0f1;
            padding: 15px 20px;
            text-align: center;
            color: #7f8c8d;
            font-size: 0.9em;
        }
    </style>
</head>
<body>
    <div class="header">
        <h1>保险管理系统</h1>
        <div class="user-info">
            当前用户: <%= user %> | <a href="logout.jsp">退出</a>
        </div>
    </div>
    
    <div class="container">
        <div class="sidebar">
            <ul>
                <li><a href="index.jsp" class="active">系统首页</a></li>
                <li><a href="customer/list.do">客户管理</a></li>
                <li><a href="policy/list.do">保单管理</a></li>
                <li><a href="product/list.do">产品管理</a></li>
                <li><a href="#">报表统计</a></li>
                <li><a href="#">系统设置</a></li>
            </ul>
        </div>
        
        <div class="main-content">
            <div class="welcome">
                <h2>欢迎使用保险管理系统</h2>
                <p>本系统用于管理保险客户、保单和产品信息。</p>
                
                <div class="stats">
                    <div class="stat-box">
                        <div class="stat-number">1,248</div>
                        <div>客户总数</div>
                    </div>
                    <div class="stat-box">
                        <div class="stat-number">3,456</div>
                        <div>保单总数</div>
                    </div>
                    <div class="stat-box">
                        <div class="stat-number">15</div>
                        <div>产品种类</div>
                    </div>
                </div>
                
                <h3>系统功能</h3>
                <ul>
                    <li>客户信息管理 - 添加、编辑、查询客户信息</li>
                    <li>保单管理 - 创建、维护、查询保单信息</li>
                    <li>产品管理 - 管理保险产品信息和费率</li>
                    <li>报表统计 - 生成各类业务报表</li>
                </ul>
            </div>
        </div>
    </div>
    
    <div class="footer">
        <p>© 2023 保险管理系统. 保留所有权利.</p>
    </div>
</body>
</html>