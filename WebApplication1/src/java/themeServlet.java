/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

//import java.io.IOException;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//
//@WebServlet("/theme")
//public class themeServlet extends HttpServlet {
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        response.setContentType("text/html");
//        response.getWriter().println("<html><head><title>Select Theme</title></head><body>");
//        response.getWriter().println("<h2>Select your theme</h2>");
//        response.getWriter().println("<form method='POST'>");
//        response.getWriter().println("<select name='theme'>");
//        response.getWriter().println("<option value='default'>Default</option>");
//        response.getWriter().println("<option value='dark'>Dark</option>");
//        response.getWriter().println("<option value='light'>Light</option>");
//        response.getWriter().println("</select>");
//        response.getWriter().println("<input type='submit' value='Save'>");
//        response.getWriter().println("</form>");
//        response.getWriter().println("<p><a href='visit'>Back to Visits</a></p>");
//        response.getWriter().println("</body></html>");
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        String theme = request.getParameter("theme");
//
//        if (theme != null) {
//            Cookie themeCookie = new Cookie("userTheme", theme);
//            themeCookie.setMaxAge(7 * 24 * 60 * 60); // 7 days
//            response.addCookie(themeCookie);
//        }
//
//        response.sendRedirect("visit");
//    }
//}
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class themeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        response.getWriter().println("<html><head><title>Select Theme</title></head><body>");
        response.getWriter().println("<h2>Select your theme</h2>");
        response.getWriter().println("<form method='POST'>");
        response.getWriter().println("<select name='theme'>");
        response.getWriter().println("<option value='default'>Default</option>");
        response.getWriter().println("<option value='dark'>Dark</option>");
        response.getWriter().println("<option value='light'>Light</option>");
        response.getWriter().println("</select>");
        response.getWriter().println("<input type='submit' value='Save'>");
        response.getWriter().println("</form>");
        response.getWriter().println("<p><a href='visit'>Back to Visits</a></p>");
        response.getWriter().println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String theme = request.getParameter("theme");

        if (theme != null) {
            Cookie themeCookie = new Cookie("userTheme", theme);
            themeCookie.setMaxAge(7 * 24 * 60 * 60); // Cookie lasts 7 days
            response.addCookie(themeCookie);
        }

        response.sendRedirect("visit");
    }
}


//import java.io.IOException;
//import java.io.PrintWriter;
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
///**
// *
// * @author User1
// */
//public class themeServlet extends HttpServlet {
//
//    /**
//     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
//     * methods.
//     *
//     * @param request servlet request
//     * @param response servlet response
//     * @throws ServletException if a servlet-specific error occurs
//     * @throws IOException if an I/O error occurs
//     */
//    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        response.setContentType("text/html;charset=UTF-8");
//        try (PrintWriter out = response.getWriter()) {
//            /* TODO output your page here. You may use following sample code. */
//            out.println("<!DOCTYPE html>");
//            out.println("<html>");
//            out.println("<head>");
//            out.println("<title>Servlet themeServlet</title>");            
//            out.println("</head>");
//            out.println("<body>");
//            out.println("<h1>Servlet themeServlet at " + request.getContextPath() + "</h1>");
//            out.println("</body>");
//            out.println("</html>");
//        }
//    }
//
//    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
//    /**
//     * Handles the HTTP <code>GET</code> method.
//     *
//     * @param request servlet request
//     * @param response servlet response
//     * @throws ServletException if a servlet-specific error occurs
//     * @throws IOException if an I/O error occurs
//     */
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        processRequest(request, response);
//    }
//
//    /**
//     * Handles the HTTP <code>POST</code> method.
//     *
//     * @param request servlet request
//     * @param response servlet response
//     * @throws ServletException if a servlet-specific error occurs
//     * @throws IOException if an I/O error occurs
//     */
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        processRequest(request, response);
//    }
//
//    /**
//     * Returns a short description of the servlet.
//     *
//     * @return a String containing servlet description
//     */
//    @Override
//    public String getServletInfo() {
//        return "Short description";
//    }// </editor-fold>
//
//}
