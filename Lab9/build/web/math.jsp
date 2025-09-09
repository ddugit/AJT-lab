<%-- 
    Document   : math
    Created on : Sep 9, 2025, 2:07:39 PM
    Author     : User1
--%>

<%@page import="java.io.PrintWriter"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    </head>
    <body>
       <% 
          int n1 = Integer.parseInt(request.getParameter("num1")); 
          int n2 = Integer.parseInt(request.getParameter("num2"));
          if(n1 ==0 || n2== 0)
          {
              response.sendRedirect("error.jsp");
          } 
          else{
            
              Cookie name1 = new Cookie("num1","prithviraj");
              Cookie  name2 = new Cookie("num2","vasu");
              HttpSession ht = new HttpSession();
              response.addCookie(name1);
              response.addCookie(name2);
              response.sendRedirect("successful.jsp");
          }
             // @page errorPage="error.jsp";
          
       %>
    </body>
</html>
