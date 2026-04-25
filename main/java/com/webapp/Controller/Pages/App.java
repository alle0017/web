package com.webapp.Controller.Pages;

import java.io.IOException;
import java.util.HashMap;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.webapp.Services.TemplateService;

@WebServlet("/app/home")
public class App extends HttpServlet {
      private static final long serialVersionUID = 1L;
      private static final String appPath = "app";

      @Override
      protected void doGet(HttpServletRequest request, HttpServletResponse response)
                  throws ServletException, IOException {
            TemplateService
                        .instance(getServletContext())
                        .render(appPath, request, response, new HashMap<>());
      }

      @Override
      protected void doPost(HttpServletRequest request, HttpServletResponse response)
                  throws ServletException, IOException {
            doGet(request, response);
      }
}
