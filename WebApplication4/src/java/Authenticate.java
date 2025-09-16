/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author User1
 */

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class Authenticate implements Filter {

    public void init(FilterConfig config) throws ServletException {}

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // Only filter POST /login requests
        if ("POST".equalsIgnoreCase(req.getMethod()) && req.getRequestURI().endsWith("/login")) {
            String username = req.getParameter("username");
            String password = req.getParameter("password");

            // Simple hardcoded check (replace with DB logic)
            if ("admin".equals(username) && "password".equals(password)) {
                HttpSession session = req.getSession();
                session.setAttribute("user", username);
                res.sendRedirect(req.getContextPath() + "/home.jsp");
            } else {
                request.setAttribute("error", "Invalid username or password");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }
        } else {
            chain.doFilter(request, response);
        }
    }

    public void destroy() {}
}
