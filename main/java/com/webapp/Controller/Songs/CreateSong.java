package com.webapp.Controller.Songs;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import com.webapp.Beans.RequestContext;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Dao.FileSystemDao;
import com.webapp.Dao.UserDao;
import com.webapp.Exceptions.DataBaseProcessingException;
import com.webapp.Exceptions.DuplicatedFileException;
import com.webapp.Exceptions.FileIOException;
import com.webapp.Exceptions.GenreNotValidException;
import com.webapp.Exceptions.UserNotFoundException;
import com.webapp.Services.SongService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@MultipartConfig
@WebServlet("/app/create-song")
public class CreateSong extends DataBaseServlet {
      private static final long serialVersionUID = 1L;

      // init is inherited

      @Override
      protected void doPost(HttpServletRequest request, HttpServletResponse response)
                  throws ServletException, IOException {
            RequestContext ctx = new RequestContext(request);
            FileSystemDao fileSystemDao = new FileSystemDao(getServletContext().getRealPath("/uploads"));

            String songName = request.getParameter("songName");
            String artistName = request.getParameter("artistName");
            String date = request.getParameter("date"); // date format: yyyy-mm-dd
            String genre = request.getParameter("genre");
            String albumName = request.getParameter("albumName");
            Part albumImagePart = request.getPart("albumImage"); // Retrieves <input type="file"
                                                                 // name="albumFile">
            Part audioPart = request.getPart("audioFile"); // Retrieves <input type="file"
                                                           // name="audioFile">

            // basic checks
            if (albumImagePart == null || audioPart == null || songName.isEmpty()
                        || artistName.isEmpty() || date.isEmpty() || genre.isEmpty()
                        || albumName.isEmpty()) {

                  response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Inserted null or empty arguments");

            } else {

                  // basic mime controls
                  String imageContentType = albumImagePart.getContentType();
                  String audioContentType = audioPart.getContentType();

                  if (!imageContentType.startsWith("image")) {
                        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Incorrect arguments: passing object that is not an image");

                  } else if (!audioContentType.startsWith("audio")) {
                        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Incorrect arguments: passing object that is not an audio file");
                  }

                  else {

                        try {

                              String username = null;
                              Connection connection = getConnection();
                              // retrieving the username
                              username = new UserDao(connection).getUsername(ctx.getUserId());

                              if (username != null) {
                                    
                                    // storing locally all the media
                            	  	fileSystemDao.storeImage(username, albumName, albumImagePart);
                            	  	fileSystemDao.storeAudio(username, songName, albumName, audioPart);

                                    // retrieving path where media is saved
                                    String albumImagePath =
                                                fileSystemDao.getImageUrl(request.getContextPath(),
                                                            username, albumName, albumImagePart);
                                    String audioPath =
                                                fileSystemDao.getAudioUrl(request.getContextPath(),
                                                            username, songName, albumName, audioPart);

                                    // create song
                                    new SongService(connection).create(ctx.getUserId(), songName, artistName, date,
                                                albumName, genre, audioPath, albumImagePath);
                                    
                                    releaseConnection(connection);

                                    response.setStatus(HttpServletResponse.SC_OK);
                              } else {
                                    // username is null
                                    response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "User not found in database");

                              }

                        } catch (SQLException e) {
                              e.printStackTrace();
                              response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Internal database exception when requesting username");

                        } catch (DataBaseProcessingException e) {
                              e.printStackTrace();
                              response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Internal database exception when creating a song");


                        } catch (DuplicatedFileException e) {
                              e.printStackTrace();
                              response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Inserted song already exist");


                        } catch (FileIOException e) {
                              e.printStackTrace();
                              response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Write operation failed on storing new song");


                        } catch (UserNotFoundException e) {
                              e.printStackTrace();
                              response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "User id found no match in database: redirectino to login");

                        } catch (GenreNotValidException e) {
                              e.printStackTrace();
                              response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Genre is not recognized by application");

                        }
                  }
            }
      }
}
