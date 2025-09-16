<%-- 
    Document   : newjsp
    Created on : Sep 16, 2025, 11:12:59 AM
    Author     : User1
--%>


<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><title>Login Page</title></head>
<body>
    <h2>Login</h2>
    <form action="login" method="post">
        Username: <input type="text" name="username" required /><br/>
        Password: <input type="password" name="password" required /><br/>
        <input type="submit" value="Login" />
    </form>
    <p style="color:red;">
        <% String error = (String) request.getAttribute("error");
           if (error != null) { out.print(error); }
        %>
    </p>
</body>
</html>
