<%-- 
    Document   : logout
    Created on : Sep 16, 2025, 11:29:35 AM
    Author     : User1
--%>

<%@ page language="java" session="true" %>
<%
    session.invalidate();
    response.sendRedirect("login.jsp");
%>

