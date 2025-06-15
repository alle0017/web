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

      private final Path root;

      public FileSystemDao(String path) {
            this.root = Paths.get(path).toAbsolutePath().normalize();
      }

      private Path getPathToFile(String username, String category, String filename) {
            return root.resolve(Paths.get(username, category, filename)).normalize();
      }

      public String getFileExtension(Part part) {
            String filename = Paths.get(part.getSubmittedFileName()).getFileName().toString();
            int dotIndex = filename.lastIndexOf('.');
            if (dotIndex != -1 && dotIndex < filename.length() - 1) {
                  return filename.substring(dotIndex).toLowerCase();
            }
            return ""; // No extension found
      }

      private void storeFile(String username, String category, String name, Part webFile)
                  throws DuplicatedFileException, FileIOException {
            String extension = getFileExtension(webFile);
            String filename = name + extension;
            Path path = getPathToFile(username, category, filename);


            if (category.equals("audio") && Files.exists(path)) {
                  throw new DuplicatedFileException(filename);
            }


            try {
                  Files.createDirectories(path.getParent());
                  Files.copy(webFile.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                  throw new FileIOException(filename, e.getMessage());
            }
      }

      private String asUrl(String serverPath, String username, String category, String filename)
                  throws FileIOException {
            Path path = getPathToFile(username, category, filename);

            if (!Files.exists(path)) {
                  throw new FileIOException(path.toString(), "File does not exist");
            }

            return serverPath + "/uploads/" + username + "/" + category + "/" + filename;
      }

      /**
       * Stores an audio file uploaded by the user.
       *
       * @param username the user who uploaded the file
       * @param webFile the file part from the request
       * @throws DuplicatedFileException if a file with the same name already exists
       * @throws FileIOException if writing the file fails
       */
      public void storeAudio(String username, String name, String albumName, Part webFile)
                  throws DuplicatedFileException, FileIOException {
            
            // using a combination of song name + album name to allow duplication control
            String savedSongName = name.concat(" - ").concat(albumName);
            storeFile(username, "audio", savedSongName, webFile);
      }

      /**
       * Returns the public URL to the user's uploaded audio.
       *
       * @param serverName the name of the server (from request.getServerName())
       * @param username the user who owns the file
       * @param filename the audio filename
       * @return the public URL to access the audio file
       * @throws FileIOException if the file doesn't exist
       */
      public String getAudioUrl(String serverName, String username, String songName, String albumName, Part file)
                  throws FileIOException {
            String savedSongName = songName.concat(" - ").concat(albumName);
            return asUrl(serverName, username, "audio", savedSongName + getFileExtension(file));
      }

      /**
       * Stores an image file uploaded by the user.
       *
       * @param username the user who uploaded the file
       * @param webFile the file part from the request
       * @throws DuplicatedFileException if a file with the same name already exists
       * @throws FileIOException if writing the file fails
       */
      public void storeImage(String username, String name, Part webFile)
                  throws DuplicatedFileException, FileIOException {
            storeFile(username, "images", name, webFile);

      }

      /**
       * Returns the public URL to the user's uploaded image.
       *
       * @param serverName the name of the server (from request.getServerName())
       * @param username the user who owns the file
       * @param filename the image filename
       * @return the public URL to access the image file
       * @throws FileIOException if the file doesn't exist
       */
      public String getImageUrl(String serverName, String username, String filename, Part file)
                  throws FileIOException {
            return asUrl(serverName, username, "images", filename + getFileExtension(file));
      }
}
