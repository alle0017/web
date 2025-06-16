package com.webapp.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.webapp.Beans.Song;
import jakarta.servlet.http.Part;

public class SongDao {
      public static final String getSongInfo =
                  "SELECT name, album_name, audio_path, artist, publication, cover, genre "
                              + "FROM song " + "WHERE user_id = ? AND id = ?";
      public static final String getSongsFromUser =
                  "SELECT name, album_name, artist, publication, cover, genre, id " + "FROM song "
                              + "WHERE user_id = ?";

      public static final String getAudioPath =
                  "SELECT audio_path " + "FROM song " + "WHERE user_id = ? AND id = ?";

      public static final String getGenreWithName =
                  "SELECT name " + "FROM genre_type " + "WHERE name = ?";

      public static final String getGenreWithId =
                  "SELECT name " + "FROM genre_type " + "WHERE id = ?";

      public static final String getAllGenres = "Select name " + "FROM genre_type";

      public static final String createSong =
                  "INSERT INTO song (name, audio_path, user_id, album_name, artist, publication, cover, genre)\n"
                              + "SELECT ?,?,?,?,?,?,?,id from genre_type where name = ?";

      private final Connection connection;

      public SongDao(Connection connection) {
            this.connection = connection;
      }

      public Song getSongInfo(int userId, int songId) throws SQLException {
            // return null if result doesn't exist
            Song song = null;
            PreparedStatement query = null;

            try {
                  query = connection.prepareStatement(getSongInfo);
                  query.setInt(1, userId);
                  query.setInt(2, songId);
                  ResultSet result = query.executeQuery();

                  if (result.isBeforeFirst()) {// result exists

                        song = new Song();
                        result.next();

                        song.setName(result.getString("name"));
                        song.setAlbumName(result.getString("album_name"));
                        song.setArtist(result.getString("artist"));
                        song.setPublication(result.getDate("publication"));
                        song.setCover(result.getString("cover"));
                        song.setGenre(result.getInt("genre"));
                        song.setAudioPath(result.getString("audio_path"));

                  }
            } finally {
                  if (query != null) {
                        query.close();
                  }
            }
            return song;
      }

      /**
       * Gets all the user songs from database given a user id
       * 
       * @param userId
       * @return The list of all the user's songs (cannot be null, but can be empty)
       * @throws SQLException
       */
      public List<Song> getAllSongsFromUser(int userId) throws SQLException {
            List<Song> songs = new ArrayList<>();
            PreparedStatement query = null;

            try {
                  query = connection.prepareStatement(getSongsFromUser);
                  query.setInt(1, userId);

                  System.out.println(userId);
                  ResultSet result = query.executeQuery();
                  if (result.isBeforeFirst()) {// result exist

                        while (result.next()) {
                              Song userSong = new Song();

                              userSong.setName(result.getString("name"));
                              userSong.setAlbumName(result.getString("album_name"));
                              userSong.setArtist(result.getString("artist"));
                              userSong.setPublication(result.getDate("publication"));
                              userSong.setCover(result.getString("cover"));
                              userSong.setGenre(result.getInt("genre"));
                              userSong.setId(result.getInt("id"));

                              songs.add(userSong);
                        }
                  }
            } finally {
                  if (query != null) {
                        query.close();
                  }
            }

            return songs;
      }

      public String getAudioPath(int userId, int songId) throws SQLException {
            String audioPath = null;
            PreparedStatement query = null;

            try {
                  query = connection.prepareStatement(getAudioPath);
                  query.setInt(1, userId);
                  query.setInt(2, songId);
                  ResultSet queryResult = query.executeQuery();

                  if (!queryResult.next()) {
                        audioPath = queryResult.getString("audio_path");
                  } else {
                        audioPath = "";
                  }

            } finally {
                  if (query != null) {
                        query.close();
                  }
            }

            return audioPath;
      }

      public Part getSong(String absolutePath, int userId, int songId) {
            Part audio = null;
            FileSystemDao fileSystemDao = new FileSystemDao(absolutePath);
            return null;
      }

      public boolean isGenreValid(String genre) throws SQLException {
            PreparedStatement query = null;

            try {
                  query = connection.prepareStatement(getGenreWithName);
                  query.setString(1, genre);
                  ResultSet result = query.executeQuery();
                  // if result contains a value, genre is correct
                  if (result.next()) {
                        query.close();
                        return true;
                  }
                  // if it isn't, return false
            } finally {
                  if (query != null) {
                        query.close();
                  }
            }

            return false;
      }

      public String getGenre(int genreId) throws SQLException {
            PreparedStatement query = null;
            String genre = null;

            try {
                  query = connection.prepareStatement(getGenreWithId);
                  query.setInt(1, genreId);
                  ResultSet result = query.executeQuery();
                  // if result contains a value, genre is correct
                  if (result.next()) {
                        genre = result.getString("name");
                  }
                  // if it isn't, return false
            } finally {
                  if (query != null) {
                        query.close();
                  }
            }
            return genre;
      }

      public List<String> getAllGenres() throws SQLException {
            List<String> genres = new ArrayList<>();
            PreparedStatement query = null;

            try {
                  query = connection.prepareStatement(getAllGenres);
                  ResultSet result = query.executeQuery();

                  while (result.next()) {
                        genres.add(result.getString("name"));
                  }
            } finally {
                  if (query != null) {
                        query.close();
                  }
            }

            return genres;
      }

      public void create(int userId, String songName, String artistName, String date,
                  String albumName, String genre, String audioPath, String albumImagePath)
                  throws SQLException {
            PreparedStatement query = null;

            try {
                  System.out.println(date);
                  query = connection.prepareStatement(createSong);
                  query.setString(1, songName);
                  query.setString(2, audioPath);
                  query.setInt(3, userId);
                  query.setString(4, albumName);
                  query.setString(5, artistName);
                  query.setDate(6, java.sql.Date.valueOf(date));
                  query.setString(7, albumImagePath);
                  query.setString(8, genre);

                  query.executeUpdate();

            } finally {
                  if (query != null) {
                        query.close();
                  }
            }


      }
}
