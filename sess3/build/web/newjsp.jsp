<%-- 
    Document   : newjsp
    Created on : Sep 9, 2025, 11:27:42 AM
    Author     : User1
--%>

<%@page import="java.util.Enumeration"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello World!</h1>
        <%="hello"%>
         <%! int count=0; %>
         
          <% Enumeration<String> e=request.getParameterNames();%>
          
          <%
              count++;
              System.out.println(count);
              out.println(count);
              while(e.hasMoreElements()){
              out.println(e.nextElement());
              } %>
    </body>
</html>
