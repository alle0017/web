package com.webapp.Controller.Filters;

import java.io.IOException;
import com.webapp.Services.TokenService;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebFilter("/app/*")
public class AuthFilter implements Filter {
      @Override
      public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
                  throws IOException, ServletException {
            HttpServletRequest req = (HttpServletRequest) request;
            HttpServletResponse res = (HttpServletResponse) response;
            TokenService service = new TokenService();

            if (service.validateRequest(req)) {
                  // access permitted
                  chain.doFilter(request, response);
                  return;
            }

            // access denied
            // redirect to the login

            // req.getRequestDispatcher().forward(request,response);
            res.sendRedirect(req.getContextPath() + "/login");
      }
}
