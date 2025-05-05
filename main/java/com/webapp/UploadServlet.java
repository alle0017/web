package com.webapp;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.InputStream;

import jakarta.servlet.annotation.MultipartConfig;

@MultipartConfig
public class UploadServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Part filePart = request.getPart("audioFile"); // Retrieves <input type="file" name="audioFile">

        String fileName = filePart.getSubmittedFileName(); // Optional: get original filename
        String contentType = filePart.getContentType();    // e.g., "audio/mpeg", "audio/wav"
        InputStream fileContent = filePart.getInputStream(); // Actual file bytes
    }
}
