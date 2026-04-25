package com.webapp.Beans;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public class RequestContext {
      private final HttpSession session;

      public RequestContext(HttpServletRequest req) {    
            session = req.getSession();
      }

      public Integer getUserId() {
            return (Integer)session.getAttribute("userId");
      }

      public RequestContext setUserId(Integer id) {
            session.setAttribute("userId", id);
            return this;
      }

      public boolean hasUserId() {
            return session.getAttribute("userId") != null;
      }
}
