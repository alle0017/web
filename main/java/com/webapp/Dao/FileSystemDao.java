package com.webapp.Dao;

import jakarta.servlet.http.*;
import java.io.*;

import com.webapp.Exceptions.DuplicatedFileException;
import com.webapp.Exceptions.FileIOException;

public class FileSystemDao {

      /**
       * path is referred from "webapp" in java
       */
      final private static String ROOT = "../../../webapp/uploads";

      private String getPathToPrivateFile( String username, String name ){
            return ROOT + "/" + username + "/" + name;
      }

      private String audioDir( String username ) {
            return username + "/audio";
      }

      private String imageDir( String username ) {
            return username + "/images";
      }

      private void storeFile( String username, Part webFile ) throws DuplicatedFileException,FileIOException {
            String name = webFile.getName();

            File file = new File(getPathToPrivateFile(username, name));

            if ( file.exists() ) {
                  throw new DuplicatedFileException(name);
            }
            try (FileOutputStream outputStream = new FileOutputStream(file)) {
                  InputStream stream = webFile.getInputStream();
                  byte[] buffer = new byte[8192];
                  int bytesRead;

                  while ((bytesRead = stream.read(buffer)) != -1) {
                      outputStream.write(buffer, 0, bytesRead);
                  }
            }catch (IOException e) {
                  throw new FileIOException(name, e.getMessage());
            }
      }

      private String asUrl( String servername, String username, String filename ) throws FileIOException {
            File file = new File(getPathToPrivateFile(username, filename));

            if ( !file.exists() ) {
                  throw new FileIOException(filename, "file doesn't exists");
            }

            return "http://"+ servername +"/uploads/"+username+"/"+filename;
      }

      /**
       * store an user sended Audio
       * @param username - user that uploaded the audio
       * @param webFile - part present in the request
       * @throws DuplicatedFileException fired if a file ith the same name already exists
       * @throws FileIOException fired if Write operation fails
       */
      public void storeAudio( String username, Part webFile ) throws DuplicatedFileException,FileIOException {
            storeFile(audioDir(username), webFile);
      }

      /**
       * @param servername - name of the server. Can be retrieved using `request.getServerName()`. used to 
       * compose the url to send to the client. Cannot be retrieved reliably except in doGet/doPost
       * @param username - name of the user that made the request
       * @param filename - audio requested
       * @return url that points at the audio
       * @throws FileIOException if the audio doesn't exists
       */
      public String getAudioUrl( String servername, String username, String filename ) throws FileIOException {
            return asUrl(servername, audioDir(username), filename);
      }

      /**
       * store an user sended Image
       * @param username - user that uploaded the image
       * @param webFile - part present in the request
       * @throws DuplicatedFileException fired if a file ith the same name already exists
       * @throws FileIOException fired if Write operation fails
       */
      public void storeImage( String username, Part webFile ) throws DuplicatedFileException,FileIOException{
            storeFile(imageDir(username), webFile);
      }

      /**
       * @param servername - name of the server. Can be retrieved using `request.getServerName()`. used to 
       * compose the url to send to the client. Cannot be retrieved reliably except in doGet/doPost
       * @param username - name of the user that made the request
       * @param filename - image requested
       * @return url that points at the image
       * @throws FileIOException if the image doesn't exists
       */
      public String getImageUrl( String servername, String username, String filename ) throws FileIOException {
            return asUrl(servername, imageDir(username), filename);
      }
}
