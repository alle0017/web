package com.webapp.Dao;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import com.webapp.Exceptions.DuplicatedFileException;
import com.webapp.Exceptions.FileIOException;
import jakarta.servlet.http.Part;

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

            Path path = Paths.get(getPathToPrivateFile(username, name));

            if ( Files.exists(path) ) {
                  throw new DuplicatedFileException(name);
            }

            try {
                  Files.copy(webFile.getInputStream(),path, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                  throw new FileIOException(name, e.getMessage());
            }
      }

      private String asUrl( String servername, String username, String filename ) throws FileIOException {
            Path path = Paths.get(getPathToPrivateFile(username, filename));

            if ( !Files.exists(path) ) {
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
