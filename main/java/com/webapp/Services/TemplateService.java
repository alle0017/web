package com.webapp.Services;

import java.io.IOException;
import java.util.Map;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.WebApplicationTemplateResolver;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class TemplateService {

      private static TemplateService instance;
      private final TemplateEngine engine;
      private final JakartaServletWebApplication app;

      public static TemplateService instance(ServletContext ctx) {
            synchronized (TemplateService.class) {
                  if (instance == null) {
                        instance = new TemplateService(ctx);
                  }
            }

            return instance;
      }

      private TemplateService(ServletContext ctx) {
            app = JakartaServletWebApplication.buildApplication(ctx);
            WebApplicationTemplateResolver templateResolver = new WebApplicationTemplateResolver(app);

            templateResolver.setTemplateMode(TemplateMode.HTML);
            engine = new TemplateEngine();
            engine.setTemplateResolver(templateResolver);
            templateResolver.setPrefix("/WEB-INF/pages/");
            templateResolver.setSuffix(".html");
      }

      public TemplateService render(String path, HttpServletRequest req, HttpServletResponse res,
                  Map<String, Object> params)
                  throws IOException {
            WebContext ctx = new WebContext(app.buildExchange(req, res), req.getLocale());
            // Set response encoding
            res.setContentType("text/html;charset=UTF-8");

            if (params.size() > 0) {
                  params.forEach((k, v) -> ctx.setVariable(k, v));
            }
            // Render template
            engine.process(path, ctx, res.getWriter());
            return this;
      }
}
