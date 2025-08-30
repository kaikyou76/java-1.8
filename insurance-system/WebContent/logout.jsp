<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // 清除会话
    session.invalidate();
    
    // 跳转到登录页面
    response.sendRedirect("login.jsp");
%>