package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MyServlet extends HttpServlet {

    private String configParam;

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        // Get config parameter (ServletConfig)
        configParam = config.getInitParameter("configParam");

        // Access ServletContext and log
        ServletContext context = config.getServletContext();
        context.log("MyServlet initialized. configParam = " + configParam);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get context parameter (ServletContext)
        ServletContext context = getServletContext();
        String contextParam = context.getInitParameter("contextParam");

        out.println("<html><body>");
        out.println("<h2>ServletConfig Parameter:</h2>");
        out.println("<p>" + configParam + "</p>");
        out.println("<h2>ServletContext Parameter:</h2>");
        out.println("<p>" + contextParam + "</p>");
        out.println("</body></html>");
    }
}
