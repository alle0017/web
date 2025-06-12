package com.webapp.Controller.Songs;

import java.io.IOException;
import java.sql.SQLException;
import com.webapp.Beans.RequestContext;
import com.webapp.Exceptions.DataBaseProcessingException;
import com.webapp.Exceptions.DuplicatedFileException;
import com.webapp.Exceptions.FileIOException;
import com.webapp.Exceptions.GenreNotValidException;
import com.webapp.Exceptions.UserNotFoundException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import com.webapp.Dao.UserDao;

@WebServlet("/app/create-song")
public class CreateSong extends SongBaseServlet{
    private static final long serialVersionUID = 1L;

    @Override
    public void init() throws ServletException {
        super.init();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException{

        RequestContext ctx = new RequestContext(request);

        String songName = request.getParameter("songName");
        String artistName = request.getParameter("artistName");
        String date = request.getParameter("date"); //date format: yyyy-mm-dd
        String genre = request.getParameter("genre");
        String albumName = request.getParameter("albumName");
        Part albumImagePart = request.getPart("albumFile");    // Retrieves <input type="file" name="albumFile">
        Part audioPart = request.getPart("audioFile"); // Retrieves <input type="file" name="audioFile">

        //basic checks
        if(songName == ""
                || songName.isEmpty()
                || artistName == ""
                || artistName.isEmpty()
                || date == ""
                || date.isEmpty()
                || genre == ""
                || genre.isEmpty()
                || albumName == ""
                || albumName.isEmpty()
                || albumImagePart == null
                || audioPart==null) {

            response.sendRedirect(request.getContextPath()
                    + "/song-creation?error=Incorrect arguments: passing null or empty arguments");

        }
        else {

            //basic mime controls
            String imageContentType = albumImagePart.getContentType();
            String audioContentType = audioPart.getContentType();

            if(!imageContentType.startsWith("image")) {
                response.sendRedirect(request.getContextPath()
                        + "/song-creation?error=Incorrect arguments: passing object that is not an image");
            }
            else if(!audioContentType.startsWith("audio")) {
                response.sendRedirect(request.getContextPath()
                        + "/song-creation?error=Incorrect arguments: passing object that is not an audio file");
            }

            else {

                try {
                    // storing locally all the media
                    fileSystemDao.storeImage(albumName, albumImagePart);
                    fileSystemDao.storeAudio(songName, audioPart);
                    String username = null;

                    // retrieving the username
                    username = userDao.getUsername(ctx.getUserId());

                    if(username != null) {
                        // retrieving path where media is saved
                        String audioPath = fileSystemDao.getAudioUrl(request.getServerName(), username, songName);
                        String albumImagePath = fileSystemDao.getImageUrl(request.getServerName(), username, albumName);

                        // create song
                        songService.create(ctx.getUserId(), songName, artistName, date,
                                albumName, genre, audioPath, albumImagePath);

                        //if creation is successful, redirect to home with message (not nice)
                        response.sendRedirect(request.getContextPath()
                                + "/home?error=Song created successfully!");
                    }
                    else {
                        //username is null
                        response.sendRedirect(request.getContextPath()
                                + "/login?error= Song creation failed due to user null");
                    }


                } catch (SQLException e){
                    e.printStackTrace();
                    response.sendRedirect(request.getContextPath()
                            + "/song-creation?error=Internal database exception when requesting username");

                } catch (DataBaseProcessingException e) {
                    e.printStackTrace();
                    response.sendRedirect(request.getContextPath()
                            + "/song-creation?error=Internal database exception when creating a song");

                } catch (DuplicatedFileException e) {
                    e.printStackTrace();
                    response.sendRedirect(request.getContextPath()
                            + "/song-creation?error=Inserted song already exist");

                } catch (FileIOException e) {
                    e.printStackTrace();
                    response.sendRedirect(request.getContextPath()
                            + "/song-creation?error=Write operation failed on storing new song");

                } catch (UserNotFoundException e) {
                    e.printStackTrace();
                    response.sendRedirect(request.getContextPath()
                            + "/login?error=User id found no match in database: redirected to login page");
                } catch (GenreNotValidException e) {
                    e.printStackTrace();
                    response.sendRedirect(request.getContextPath()
                            + "/song-creation?error=Inserted genre is not recognized by the application");
                }
            }
        }
    }
}
