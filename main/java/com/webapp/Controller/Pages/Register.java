package com.webapp.Controller.Pages;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import com.webapp.Services.TemplateService;
import com.webapp.Services.TokenService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class Register extends HttpServlet {
      private static final long serialVersionUID = 1L;
      private static final String loginPath = "login";

      @Override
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

            params.put("type", "register");

            TemplateService
                        .instance(getServletContext())
                        .render(loginPath, request, response, params);
      }
}
