package com.webapp;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ExampleServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Set attributes
        req.setAttribute("message", "Hello from Thymeleaf and Servlet!");

        // Forward to Thymeleaf template
        req.getRequestDispatcher("/WEB-INF/templates/hello.html").forward(req, resp);
    }
}
