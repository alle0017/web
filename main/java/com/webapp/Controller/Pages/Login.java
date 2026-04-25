package com.webapp.Controller.Pages;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.webapp.Services.TemplateService;
import com.webapp.Services.TokenService;

@WebServlet("/login")
public class Login extends HttpServlet {
      private static final long serialVersionUID = 1L;
      private static final String loginPath = "login";

      protected void doGet(HttpServletRequest request, HttpServletResponse response)
                  throws ServletException, IOException {

            if (new TokenService().validateRequest(request)) {
                  response.sendRedirect(request.getContextPath() + "/app/home");
                  return;
            }
            Map<String, Object> params = new HashMap<>();
            String error = request.getParameter("error");

            if (error != null) {
                  params.put("error", error);
            }

            params.put("type", "login");

            TemplateService
                        .instance(getServletContext())
                        .render(loginPath, request, response, params);
      }
}
