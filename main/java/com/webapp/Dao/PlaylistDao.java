package com.webapp.Dao;
import java.sql.*;
import java.util.*;

import com.webapp.Beans.*;

public class PlaylistDao {
      private static final String create = "insert into playlist (name,user_id) values(?,?)";
      private static final String insertSong = 
                        "insert into playlist_song (song_id,playlist_id,ui_order)" + 
                        "select ?,playlist_id,?" +
                        "from playlist as p" + 
                        "where ? = name";
      private static final String listPlaylist = 
                        "select p.name,p.id" + 
                        "from playlist as p" +
                        "where p.user_id = ?";

      private static final String listSongs = 
                        "select s.name,s.audio_path,s.cover" + 
                        "from song as s join playlist_song as ps on s.id = ps.song_id join playlist as p on ps.playlist_id = p.id" + 
                        "where ? = ps.playlist_id and p.user_id = ?" + 
                        "order by ps.ui_order asc";

      private static final String updateSongOrder = 
                        "UPDATE playlist_song ps" +
                        "JOIN playlist p ON ps.playlist_id = p.id"  +
                        "SET ps.ui_order = ?" +
                        "WHERE ps.song_id = ? AND ps.playlist_id = ? AND p.user_id = ?;";

      private static final String getOwner = 
                        "select user_id" + 
                        "from playlist" +
                        "where id = ?";

      private final Connection connection;

      public PlaylistDao(Connection connect) {
            this.connection = connect;
      }

      private PreparedStatement createPlaylist(int userId, String name)  throws SQLException {
            PreparedStatement query;

            query = connection.prepareStatement(create);
            query.setString(1, name);
            query.setInt(2, userId);
            query.executeUpdate();
            return query;
      }

      private PreparedStatement addSongToPlaylist(String playlist, int songId, int uiOrder) throws SQLException {
            PreparedStatement query;

            query = connection.prepareStatement(insertSong);
            query.setInt(1, songId);
            query.setInt(2, uiOrder);
            query.setString(3, playlist);
            query.executeUpdate();
            return query;
      }

      private PreparedStatement changeUiOrderOfSong( int userId, int playlistId, int songId, int uiOrder ) throws SQLException {
            PreparedStatement query;

            query = connection.prepareStatement(updateSongOrder);
            query.setInt(1, uiOrder);
            query.setInt(2, songId);
            query.setInt(3, playlistId);
            query.setInt(4, userId);

            query.executeUpdate();
            return query;
      }

      public void createPlaylistWithSongs( int userId, String name, List<Song> songs ) throws SQLException {
            List<PreparedStatement> p = new ArrayList<>();

            try {
                  connection.setAutoCommit(false);

                  p.add( createPlaylist(userId, name) );

                  songs.sort((s1,s2) -> s1.getPublication().compareTo(s2.getPublication()));

                  for ( int i = 0; i < songs.size(); i++ ) {
                        Song song = songs.get(i);

                        p.add(addSongToPlaylist(name, song.getId(), i));
                  }

                  connection.commit();
            } catch (SQLException e) {
                  connection.rollback();
            } finally {
			connection.setAutoCommit(true);

                  for ( PreparedStatement statement: p ) {
                        statement.close();
                  }
            }
      }

      public List<Playlist> listAllPlaylists( int userId ) {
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
                        .setName(res.getString("name"));

                        found.add(playlist);
                  }
            } catch (SQLException e) {
                  try {
                        if ( query != null ) {
                              query.close();
                        }
                  }catch (Exception nested) {
                        System.out.println("nested error in close of statement:" + nested.getMessage());
                        nested.printStackTrace();
                  }
            }

            return found;
      }

      public List<Song> getSongsForPlaylist( int userId, int playlistId ) {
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
                        .setName(res.getString("name"));

                        found.add(song);
                  }
            } catch (SQLException e) {
                  try {
                        if ( query != null ) {
                              query.close();
                        }
                  }catch (Exception nested) {
                        System.out.println("nested error in close of statement:" + nested.getMessage());
                        nested.printStackTrace();
                  }
            }

            return found;
      }

      public void changeUiOrder( int userId, int playlistId, List<Order> changes ) throws SQLException {
            List<PreparedStatement> p = new ArrayList<>();

            try {
                  connection.setAutoCommit(false);
                  for ( Order o: changes ) {
                        p.add(changeUiOrderOfSong(userId, playlistId, o.getSongId(), o.getOrder()));
                  }
            } catch (SQLException e) {
                  connection.rollback();
            } finally {
			connection.setAutoCommit(true);

                  for ( PreparedStatement statement: p ) {
                        statement.close();
                  }
            }
      }

      public boolean isUserOwnerOf( int userId, int playlistId ) {
            PreparedStatement query = null;

            try {

                  query = connection.prepareStatement(getOwner);
                  query.setInt(1, playlistId);
                  ResultSet res = query.executeQuery();

                  return res.getInt("user_id") == userId;
            } catch (SQLException e) {
                  try {
                        if ( query != null ) {
                              query.close();
                        }
                  }catch (Exception nested) {
                        System.out.println("nested error in close of statement:" + nested.getMessage());
                        nested.printStackTrace();
                  }
            }

            return false;
      }
}
