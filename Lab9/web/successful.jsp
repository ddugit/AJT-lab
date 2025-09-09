<%-- 
    Document   : successful
    Created on : Sep 9, 2025, 2:41:21 PM
    Author     : User1
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        
    </head>
    <body>
       <% 
            Cookie[] cook = request.getCookies();
            if(cook != null){
                
                for(Cookie cookie : cook){
                    //cookie.getName().equals("name1");
                    out.println(cookie.getValue());
                }
            }
       %>
    </body>
</html>
