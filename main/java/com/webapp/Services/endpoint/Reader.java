package com.webapp.Services.endpoint;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

public class Reader<T> {
      private final HttpServletRequest req;

      public Reader(HttpServletRequest request) {
            req = request;
      }

      public T read(Class<T> c) throws IOException {
            Gson gson = new Gson();
            StringBuilder body = new StringBuilder();

            try (BufferedReader reader = req.getReader()) {
                  String line;
                  while ((line = reader.readLine()) != null) {
                        body.append(line);
                  }
            }

            // Parse JSON into Java object
            return gson.fromJson(body.toString(), c);
      }

      public List<T> readList() throws IOException {
            Type type = new TypeToken<List<T>>() {
            }.getType();

            Gson gson = new Gson();
            StringBuilder body = new StringBuilder();

            try (BufferedReader reader = req.getReader()) {
                  String line;
                  while ((line = reader.readLine()) != null) {
                        body.append(line);
                  }
            }

            // Parse JSON into Java object
            return gson.fromJson(body.toString(), type);
      }
}
