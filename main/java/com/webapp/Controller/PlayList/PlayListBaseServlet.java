package com.webapp.Controller.PlayList;

import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.PlayListService;

import jakarta.servlet.ServletException;

public class PlayListBaseServlet extends DataBaseServlet {
      private static final long serialVersionUID = 1L;
      protected PlayListService service;

      @Override
      public void init() throws ServletException {
            super.init();
            service = new PlayListService(getConnection());
      }
}
