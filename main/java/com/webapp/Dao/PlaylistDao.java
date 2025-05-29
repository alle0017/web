package com.webapp.Dao;

import java.sql.*;
import java.sql.Date;
import java.time.Instant;
import java.util.List;
import java.util.ArrayList;

import com.webapp.Beans.*;

public class PlaylistDao {
      private static final String create = "insert into playlist (name,user_id,date) values(?,?,?)";
      private static final String insertSong = "insert into playlist_song (song_id,playlist_id,ui_order)" +
                  "select ?,playlist_id,?\n" +
                  "from playlist as p\n" +
                  "where ? = name\n";
      private static final String listPlaylist = "select p.name,p.id,p.date\n" +
                  "from playlist as p\n" +
                  "where p.user_id = ?";

      private static final String listSongs = "select s.name,s.audio_path,s.cover, s.id, s.genre\n" +
                  "from song as s join playlist_song as ps on s.id = ps.song_id join playlist as p on ps.playlist_id = p.id\n"
                  +
                  "where ? = ps.playlist_id and p.user_id = ?\n" +
                  "order by ps.ui_order asc";

      private static final String updateSongOrder = "UPDATE playlist_song ps\n" +
                  "JOIN playlist p ON ps.playlist_id = p.id\n" +
                  "SET ps.ui_order = ?\n" +
                  "WHERE ps.song_id = ? AND ps.playlist_id = ? AND p.user_id = ?;";
      private static final String listAvailableSongs = "select s.name,s.audio_path,s.cover, s.id, s.genre\n" +
                  "from song as s join playlist_song as ps on s.id = ps.song_id join playlist as p on ps.playlist_id = ?\n"
                  +
                  "where (s.id,p.id) not in ps and p.user_id = ?";

      private final Connection connection;

      public PlaylistDao(Connection connect) {
            this.connection = connect;
      }

      private PreparedStatement createPlaylist(int userId, String name) throws SQLException {
            PreparedStatement query;

            query = connection.prepareStatement(create);
            query.setString(1, name);
            query.setInt(2, userId);
            query.executeUpdate();
            return query;
      }

      private PreparedStatement addSongToPlaylist(String playlist, int songId, long uiOrder) throws SQLException {
            PreparedStatement query;

            query = connection.prepareStatement(insertSong);
            query.setInt(1, songId);
            query.setLong(2, uiOrder);
            query.setString(3, playlist);
            query.executeUpdate();
            return query;
      }

      private PreparedStatement changeUiOrderOfSong(int userId, int playlistId, int songId, long uiOrder)
                  throws SQLException {
            PreparedStatement query;

            query = connection.prepareStatement(updateSongOrder);
            query.setLong(1, uiOrder);
            query.setInt(2, songId);
            query.setInt(3, playlistId);
            query.setInt(4, userId);

            query.executeUpdate();
            return query;
      }

      public void createPlaylistWithSongs(int userId, String name, List<Song> songs) throws SQLException {
            List<PreparedStatement> p = new ArrayList<>();

            try {
                  connection.setAutoCommit(false);

                  p.add(createPlaylist(userId, name));

                  songs.sort((s1, s2) -> s1.getPublication().compareTo(s2.getPublication()));

                  for (int i = 0; i < songs.size(); i++) {
                        Song song = songs.get(i);

                        p.add(addSongToPlaylist(name, song.getId(), i));
                  }

                  connection.commit();
            } catch (SQLException e) {
                  connection.rollback();
                  e.printStackTrace();
            } finally {
                  connection.setAutoCommit(true);

                  for (PreparedStatement statement : p) {
                        statement.close();
                  }
            }
      }

      public List<Playlist> listAllPlaylists(int userId) {
            PreparedStatement query = null;
            List<Playlist> found = new ArrayList<>();

            try {

                  query = connection.prepareStatement(listPlaylist);
                  query.setInt(1, userId);
                  ResultSet res = query.executeQuery();

                  while (res.next()) {
                        Playlist playlist = new Playlist();

                        playlist
                                    .setId(res.getInt("id"))
                                    .setName(res.getString("name"))
                                    .setDate(res.getDate("date"));

                        found.add(playlist);
                  }
            } catch (SQLException e) {
                  e.printStackTrace();
                  try {
                        if (query != null) {
                              query.close();
                        }
                  } catch (Exception nested) {
                        System.out.println("nested error in close of statement:" + nested.getMessage());
                        nested.printStackTrace();
                  }
            }

            return found;
      }

      public List<Song> getSongsForPlaylist(int userId, int playlistId) {
            PreparedStatement query = null;
            List<Song> found = new ArrayList<>();

            try {

                  query = connection.prepareStatement(listSongs);
                  query.setInt(1, playlistId);
                  query.setInt(2, userId);
                  ResultSet res = query.executeQuery();

                  while (res.next()) {
                        Song song = new Song();

                        song
                                    .setAudioPath(res.getString("audio_path"))
                                    .setCover(res.getString("cover"))
                                    .setName(res.getString("name"))
                                    .setId(res.getInt("id"))
                                    .setGenre(res.getInt("genre"));
                        found.add(song);
                  }
            } catch (SQLException e) {
                  e.printStackTrace();
                  try {
                        if (query != null) {
                              query.close();
                        }
                  } catch (Exception nested) {
                        System.out.println("nested error in close of statement:" + nested.getMessage());
                        nested.printStackTrace();
                  }
            }

            return found;
      }

      public List<Song> getSongsNotContainedInPlaylist(int userId, int playlistId) {
            PreparedStatement query = null;
            List<Song> found = new ArrayList<>();

            try {

                  query = connection.prepareStatement(listAvailableSongs);
                  query.setInt(1, playlistId);
                  query.setInt(2, userId);
                  ResultSet res = query.executeQuery();

                  while (res.next()) {
                        Song song = new Song();

                        song
                                    .setAudioPath(res.getString("audio_path"))
                                    .setCover(res.getString("cover"))
                                    .setName(res.getString("name"))
                                    .setId(res.getInt("id"))
                                    .setGenre(res.getInt("genre"));
                        found.add(song);
                  }
            } catch (SQLException e) {
                  e.printStackTrace();
                  try {
                        if (query != null) {
                              query.close();
                        }
                  } catch (Exception nested) {
                        System.out.println("nested error in close of statement:" + nested.getMessage());
                        nested.printStackTrace();
                  }
            }

            return found;
      }

      public void changeUiOrder(int userId, int playlistId, List<Integer> songs) throws SQLException {
            List<PreparedStatement> p = new ArrayList<>();

            try {
                  connection.setAutoCommit(false);

                  for (int i = 0; i < songs.size(); i++) {
                        PreparedStatement query = changeUiOrderOfSong(userId, playlistId, songs.get(i), i);
                        p.add(query);
                        query.executeUpdate();
                  }
                  connection.commit();
            } catch (SQLException e) {
                  e.printStackTrace();
                  connection.rollback();
            } finally {
                  connection.setAutoCommit(true);

                  for (PreparedStatement statement : p) {
                        statement.close();
                  }
            }
      }

      public void addSongsToPlaylist(int userId, String name, List<Integer> songs) throws SQLException {
            List<PreparedStatement> toClose = new ArrayList<>();

            try {
                  List<PreparedStatement> p = new ArrayList<>();

                  connection.setAutoCommit(false);

                  PreparedStatement check = connection
                              .prepareStatement("SELECT id FROM playlists WHERE name = ? AND user_id = ?");
                  check.setString(1, name);
                  check.setInt(2, userId);
                  toClose.add(check);

                  if (!check.executeQuery().next()) {
                        PreparedStatement createStatement = connection
                                    .prepareStatement(create);
                        createStatement.setString(1, name);
                        createStatement.setInt(2, userId);
                        createStatement.setDate(3, new Date(Instant.now().toEpochMilli()));
                        p.add(createStatement);
                  }

                  for (int i = 0; i < songs.size(); i++) {
                        Integer id = songs.get(i);
                        PreparedStatement checkSong = connection
                                    .prepareStatement("SELECT id,publication FROM songs WHERE id = ? AND user_id = ?");

                        checkSong.setInt(1, id);
                        checkSong.setInt(2, userId);

                        toClose.add(checkSong);

                        ResultSet res = checkSong.executeQuery();

                        if (res.next()) {
                              res.getDate("publication").toInstant().toEpochMilli();
                              p.add(
                                          addSongToPlaylist(
                                                      name,
                                                      id,
                                                      res.getDate("publication")
                                                                  .toInstant()
                                                                  .toEpochMilli()));
                        }
                  }

                  for (PreparedStatement update : p) {
                        update.executeUpdate();
                        toClose.add(update);
                  }

                  connection.commit();
            } catch (SQLException e) {
                  e.printStackTrace();
                  connection.rollback();
            } finally {
                  connection.setAutoCommit(true);

                  for (PreparedStatement statement : toClose) {
                        statement.close();
                  }
            }

      }
}
