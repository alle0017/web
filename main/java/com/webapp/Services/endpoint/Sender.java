package com.webapp.Services.endpoint;

import java.io.IOException;
import java.io.PrintWriter;

import com.google.gson.Gson;

import jakarta.servlet.http.HttpServletResponse;

public class Sender {
      private final PrintWriter writer;

      public Sender(HttpServletResponse res) throws IOException {
            writer = res.getWriter();

            res.setContentType("application/json");
            res.setCharacterEncoding("UTF-8");
      }

      public void send(Object obj) {
            Gson gson = new Gson();
            String json = gson.toJson(obj);

            writer.print(json);
            writer.flush();
      }
}
