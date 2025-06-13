/*package com.webapp.Services;

import java.io.IOException;
import java.net.URI;
import java.net.http.*;
import java.nio.file.Paths;

import com.webapp.Beans.ImageFile;

public class FileDownloadService {

	// create new client that will download the resources
    private final HttpClient client = HttpClient.newHttpClient();

    public ImageFile downloadFile(String urlStr) throws IOException, InterruptedException {
   
        URI uri = URI.create(urlStr);

        // build the request for the new client
        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .GET()
                .build();

        // send request and get response
        HttpResponse<byte[]> response = client.send(request, HttpResponse.BodyHandlers.ofByteArray());

        if (response.statusCode() != 200) {
        	// resource not found
            throw new IOException("Failed to download file: HTTP " + response.statusCode());
        }
        
        // get headers response, try to get Content-Type headers (Optional of string) and if there are none goes for the MIME default
        String contentType = response.headers().firstValue("Content-Type").orElse("application/octet-stream");
        String fileName = extractFileName(urlStr);

        return new ImageFile(fileName, contentType, response.body());
    }

    private String extractFileName(String urlStr) {
        try {
            URI uri = new URI(urlStr);
            return Paths.get(uri.getPath()).getFileName().toString();
        } catch (Exception e) {
            return "downloaded_file";
        }
    }
}*/