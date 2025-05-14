package com.webapp.Controller.Filters;

import java.io.IOException;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.webapp.Services.TokenService;

@WebFilter("/*")
public class AuthFilter implements Filter {
      @Override
      public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
                  throws IOException, ServletException {
            HttpServletRequest req = (HttpServletRequest) request;
            HttpServletResponse res = (HttpServletResponse) response;
            TokenService service = new TokenService();
            String path = req.getRequestURI();

            // check if the path is one that requires no auth registered
            if (path.equals("/login") || path.equals("/register")) {
                  if (!service.validateRequest(req)) {
                        // access denied
                        chain.doFilter(request, response);
                        return;
                  }

                  // access already granted
                  // redirect to home
                  res.sendRedirect("/");
            } else {
                  if (service.validateRequest(req)) {
                        // access permitted
                        chain.doFilter(request, response);
                        return;
                  }

                  // access denied
                  // redirect to the login
                  req.getRequestDispatcher("/login.jsp").forward(request, response);
            }
      }
}
