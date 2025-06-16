package com.webapp.Dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import com.webapp.Beans.Playlist;
import com.webapp.Beans.Song;

public class PlaylistDao {
      private static final String create = "insert into playlist (name,user_id,date) values(?,?,?)";
      private static final String insertSong = "insert into playlist_song (song_id,playlist_id,ui_order)" +
                  "select ?,p.id as playlist_id,?\n" +
                  "from playlist as p\n" +
                  "where ? = name\n";
      private static final String listPlaylist = "select p.name,p.id,p.date\n" +
                  "from playlist as p\n" +
                  "where p.user_id = ? order by p.date desc";
      private static final String playlist = "select p.name,p.id,p.date\n" +
                  "from playlist as p\n" +
                  "where p.user_id = ? and p.id = ?";

      private static final String listSongs = "select s.name,s.audio_path,s.cover, s.id, s.genre, s.artist\n" +
                  "from song as s join playlist_song as ps on s.id = ps.song_id join playlist as p on ps.playlist_id = p.id\n"
                  +
                  "where ps.playlist_id = ? and p.user_id = ?\n" +
                  "order by ps.ui_order asc";

      private static final String listAvailableSongs = "select s.name,s.audio_path,s.cover, s.id, s.genre\n" + //
                  "from \n" + //
                  "      song as s\n" + //
                  "where s.user_id = ? and (?,s.id) not in (select playlist_id, song_id from playlist_song)";
      private static final String updateSongOrder = "UPDATE playlist_song AS ps\n" + //
                  "SET ui_order = ? \n" + //
                  "WHERE song_id = ? AND playlist_id = ? AND ? = (\n" + //
                  "      SELECT user_id\n" + //
                  "      FROM playlist\n" + //
                  "      WHERE playlist_id = playlist.id\n" + //
                  ")";

      private final Connection connection;

      public PlaylistDao(Connection connect) {
            this.connection = connect;
      }

      private boolean create(int userId, String name) throws SQLException {
            try (PreparedStatement check = connection
                        .prepareStatement("SELECT id, custom_order FROM playlist WHERE name = ? AND user_id = ?");) {            
                  check.setString(1, name);
                  check.setInt(2, userId);

                  ResultSet result = check.executeQuery();

                  if (!result.next()) {
                        try (PreparedStatement createStatement = connection
                                    .prepareStatement(create);) {
                              createStatement.setString(1, name);
                              createStatement.setInt(2, userId);
                              createStatement.setDate(3, new Date(Instant.now().toEpochMilli()));
                              createStatement.executeUpdate();
                        }

                        return false;
                  }

                  return result.getBoolean("custom_order");
            }
      }

      private List<Song> filterPossessed(int userid, List<Integer> songs) throws SQLException {
            List<Song> filtered = new ArrayList<>();

            try (PreparedStatement checkSong = connection
                        .prepareStatement(
                                    "SELECT id, publication, artist FROM song WHERE user_id = ? AND id IN ("
                                                + songs.stream().map(s -> "?").collect(Collectors.joining(", "))
                                                + ") ORDER BY artist ASC,publication ASC");) {
                  checkSong.setInt(1, userid);

                  for (int i = 0; i < songs.size(); i++) {
                        checkSong.setInt(i + 2, songs.get(i));
                  }

                  ResultSet res = checkSong.executeQuery();
                  Set<Song> existingIds = new HashSet<>();

                  while (res.next()) {
                        existingIds.add(
                              new Song()
                              .setId(res.getInt("id"))
                              .setPublication(res.getDate("publication"))
                              .setArtist(res.getString("artist"))
                        );
                  }

                  filtered = existingIds.stream().collect(Collectors.toList());
            }

            return filtered;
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
            } finally {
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

      public Playlist getPlaylist(int userId, int id) {
            PreparedStatement query = null;
            Playlist playlist = null;

            try {

                  query = connection.prepareStatement(PlaylistDao.playlist);
                  query.setInt(1, userId);
                  query.setInt(2, id);
                  ResultSet res = query.executeQuery();

                  if (res.next()) {
                        playlist = new Playlist();

                        playlist
                                    .setId(res.getInt("id"))
                                    .setName(res.getString("name"))
                                    .setDate(res.getDate("date"));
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
            } finally {
                  try {
                        if (query != null) {
                              query.close();
                        }
                  } catch (Exception nested) {
                        System.out.println("nested error in close of statement:" + nested.getMessage());
                        nested.printStackTrace();
                  }
            }

            return playlist;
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
            } finally {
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

      private List<Song> getSongsForPlaylist(String playlistName) {
            PreparedStatement query = null;
            List<Song> found = new ArrayList<>();

            try {

                  query = connection.prepareStatement("select s.id, s.publication \n" +
                                                "from playlist_song ps join song s on ps.song_id = s.id \n" +
                                                "where ps.playlist_id = (select id from playlist p where p.name = ?)");
                  query.setString(1, playlistName);
                  ResultSet res = query.executeQuery();

                  while (res.next()) {
                        Song song = new Song();

                        song
                                    .setAudioPath(res.getString("audio_path"))
                                    .setCover(res.getString("cover"))
                                    .setName(res.getString("name"))
                                    .setId(res.getInt("id"))
                                    .setGenre(res.getInt("genre"))
                                    .setArtist(res.getString("artist"));
                                    
                        found.add(song);
                  }
            } catch (SQLException e) {
                  e.printStackTrace();
            } finally {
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
                  query.setInt(1, userId);
                  query.setInt(2, playlistId);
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
            } finally {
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
            PreparedStatement query = null;
            PreparedStatement update = null;


            try {
                  connection.setAutoCommit(false);
                  query = connection.prepareStatement(updateSongOrder);
                  update = connection.prepareStatement("UPDATE playlist SET custom_order = 1 WHERE id = ?");

                  update.setInt(1, playlistId);
                  query.setInt(3, playlistId);
                  query.setInt(4, userId);

                  for (int i = 0; i < songs.size(); i++) {
                        query.setLong(1, i);
                        query.setInt(2, songs.get(i));

                        query.addBatch();
                  }
                  query.executeBatch();
                  update.executeUpdate();
                  connection.commit();
            } catch (SQLException e) {
                  e.printStackTrace();
                  connection.rollback();
            } finally {
                  connection.setAutoCommit(true);

                  if (query != null) {
                        query.close();
                  }

                  if (update != null) {
                        update.close();
                  }
            }
      }

      public void addSongsToPlaylist(int userId, String name, List<Integer> songs) throws SQLException {
            PreparedStatement query = null;
            PreparedStatement update = null;


            try {
                  connection.setAutoCommit(false);

                  boolean custom = create(userId, name);

                  List<Song> old = getSongsForPlaylist(name);
                  List<Song> filtered = filterPossessed(userId, songs);
                  
                  query = connection.prepareStatement(insertSong);
                  query.setString(3, name);

                  if (custom) {
                        for (int i = 0; i < filtered.size(); i++) {
                              query.setInt(1, filtered.get(i).getId());
                              query.setLong(2, (i + old.size()));
                              query.addBatch();
                        }
                  } else {
                        filtered.addAll(old);
                        filtered.sort((a,b) -> { 
                              if (a.getArtist().compareTo(b.getArtist()) != 0) {
                                    return a.getArtist().compareTo(b.getArtist());
                              } 

                              return (a.getPublication().getTime() - b.getPublication().getTime()) > 0? 1: -1;
                        });

                        update = connection.prepareStatement("UPDATE playlist_song  \n" + //
                                                            "SET ui_order = ? \n" + //
                                                            "WHERE playlist_id = (\n" + //
                                                            "      SELECT p.id \n" + //
                                                            "      FROM playlist p \n" + //
                                                            "      WHERE p.name = ?\n" + //
                                                            "      ) and song_id = ?");
                        update.setString(2, name);

                        for (int i = 0; i < filtered.size(); i++) {
                              
                              System.out.println(filtered.get(i).getPublication());
                              if (old.contains(filtered.get(i))) {
                                    update.setLong(1, i);
                                    update.setInt(3, filtered.get(i).getId());
                              } else {
                                    query.setInt(1, filtered.get(i).getId());
                                    query.setLong(2, i);
                                    query.addBatch();
                              }
                        }

                        update.executeBatch();
                  }

                  query.executeBatch();

                  connection.commit();
            } catch (SQLException e) {
                  e.printStackTrace();
                  connection.rollback();
            } finally {
                  connection.setAutoCommit(true);

                  if (query != null) {
                        query.close();
                  }

                  if (update != null) {
                        update.close();
                  }
            }

      }
}
