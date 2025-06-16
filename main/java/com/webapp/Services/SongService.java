package com.webapp.Services;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.webapp.Beans.Song;
import com.webapp.Dao.SongDao;
import com.webapp.Exceptions.DataBaseProcessingException;
import com.webapp.Exceptions.GenreNotValidException;
import com.webapp.Exceptions.SongNotFoundException;

public class SongService {
      private final Connection connection;

      public SongService(Connection connection) {
            this.connection = connection;
      }

      /**
       * Returns the infos of requested user Song
       *
       * @param userId
       * @param songId
       * @return requested song
       * @throws DataBaseProcessingException SongNotFoundException
       */
      public Song getSongInfo(int userId, int songId)
                  throws DataBaseProcessingException, SongNotFoundException {

            SongDao songDao = new SongDao(connection);
            Song song = null;

            try {
                  song = songDao.getSongInfo(userId, songId);

            } catch (SQLException e) {
                  e.printStackTrace();
                  throw new DataBaseProcessingException(e);
            }

            if (song == null) {
                  throw new SongNotFoundException();

            }
            return song;
      }

      /**
       * Returns audio file of selected song
       *
       * @param userId
       * @param songId
       * @return
       * @throws Exception
       */
      public String getAudio(int userId, int songId) throws Exception {
            SongDao songDao = new SongDao(connection);
            String audioPath = null;
            try {
                  audioPath = songDao.getAudioPath(userId, songId);

            } catch (SQLException e) {
                  e.printStackTrace();
                  throw new DataBaseProcessingException(e);
            }
            if (audioPath == null) {
                  throw new SongNotFoundException();
            }
            return audioPath;
      }

      public List<String> getAllGenres() throws DataBaseProcessingException {
            SongDao songDao = new SongDao(connection);
            List<String> genres = new ArrayList<>();
            try {
                  genres = songDao.getAllGenres();
            } catch (SQLException e) {
                  e.printStackTrace();
                  throw new DataBaseProcessingException();
            }

            return genres;
      }

      public String getGenre(int genreId) throws DataBaseProcessingException {
            SongDao songDao = new SongDao(connection);
            String genre = null;
            try {
                  genre = songDao.getGenre(genreId);
            } catch (SQLException e) {
                  e.printStackTrace();
                  throw new DataBaseProcessingException();
            }
            return genre;

      }

      /**
       * Gets all the user's songs given a user id (doesn't return null, but can return empty list)
       * 
       * @param userId
       * @return
       * @throws DataBaseProcessingException
       */
      public List<Song> getAllSongsFromUser(int userId) throws DataBaseProcessingException {

            List<Song> songs = new ArrayList<>();

            try {
                  songs = new SongDao(connection).getAllSongsFromUser(userId);
            } catch (SQLException e) {
                  e.printStackTrace();
                  throw new DataBaseProcessingException();
            }

            return songs;
      }

      // create song
      public void create(int userId, String songName, String artistName, String date,
                  String albumName, String genre, String audioPath, String albumImagePath)
                  throws DataBaseProcessingException, GenreNotValidException {

            SongDao songDao = new SongDao(this.connection);
            try {
                  // verify that selected genre actually exists
                  if (songDao.isGenreValid(genre)) {

                        songDao.create(userId, songName, artistName, date, albumName, genre,
                                    audioPath, albumImagePath);

                  } else {
                        throw new GenreNotValidException();
                  }

            } catch (SQLException e) {
                  e.printStackTrace();
                  throw new DataBaseProcessingException();
            }

      }

}
