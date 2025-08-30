<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<%
    // 如果已经登录，跳转到首页
    Object user = session.getAttribute("user");
    if (user != null) {
        response.sendRedirect("index.jsp");
        return;
    }
    
    // 处理登录请求
    String username = request.getParameter("username");
    String password = request.getParameter("password");
    String action = request.getParameter("action");
    
    if ("login".equals(action) && username != null && password != null) {
        // 简单的用户名密码验证（实际系统中应该查询数据库）
        if ("admin".equals(username) && "admin123".equals(password)) {
            session.setAttribute("user", username);
            response.sendRedirect("index.jsp");
            return;
        } else {
            request.setAttribute("error", "用户名或密码错误");
        }
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>系统登录 - 保险管理系统</title>
    <style>
        body {
            font-family: "Microsoft YaHei", Arial, sans-serif;
            background-color: #ecf0f1;
            margin: 0;
            padding: 0;
        }
        
        .login-container {
            width: 400px;
            margin: 100px auto;
            background-color: white;
            border-radius: 5px;
            box-shadow: 0 1px 10px rgba(0,0,0,0.1);
            overflow: hidden;
        }
        
        .login-header {
            background-color: #2c3e50;
            color: white;
            padding: 20px;
            text-align: center;
        }
        
        .login-body {
            padding: 30px;
        }
        
        .form-group {
            margin-bottom: 20px;
        }
        
        .form-group label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #2c3e50;
        }
        
        .form-group input {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 3px;
            font-size: 16px;
            box-sizing: border-box;
        }
        
        .btn {
            width: 100%;
            padding: 12px;
            background-color: #3498db;
            color: white;
            border: none;
            border-radius: 3px;
            font-size: 16px;
            cursor: pointer;
        }
        
        .btn:hover {
            background-color: #2980b9;
        }
        
        .error-message {
            color: #e74c3c;
            background-color: #fadbd8;
            padding: 10px;
            border-radius: 3px;
            margin-bottom: 20px;
            display: <%=(request.getAttribute("error") != null) ? "block" : "none"%>;
        }
        
        .system-info {
            text-align: center;
            margin-top: 20px;
            color: #7f8c8d;
            font-size: 0.9em;
        }
    </style>
</head>
<body>
    <div class="login-container">
        <div class="login-header">
            <h2>保险管理系统</h2>
        </div>
        
        <div class="login-body">
            <div class="error-message">
                <%= (request.getAttribute("error") != null) ? request.getAttribute("error") : "" %>
            </div>
            
            <form method="post" action="login.jsp">
                <input type="hidden" name="action" value="login">
                
                <div class="form-group">
                    <label for="username">用户名</label>
                    <input type="text" id="username" name="username" value="<%= (username != null) ? username : "" %>" required>
                </div>
                
                <div class="form-group">
                    <label for="password">密码</label>
                    <input type="password" id="password" name="password" required>
                </div>
                
                <button type="submit" class="btn">登录</button>
            </form>
            
            <div class="system-info">
                <p>演示账号: admin / admin123</p>
            </div>
        </div>
    </div>
</body>
</html>