<%-- 
    Document   : home
    Created on : Sep 16, 2025, 11:29:55 AM
    Author     : User1
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" session="true" pageEncoding="UTF-8"%>
<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head><title>Home</title></head>
<body>
    <h2>Welcome, <%= session.getAttribute("user") %>!</h2>
    <a href="logout.jsp">Logout</a>
</body>
</html>

