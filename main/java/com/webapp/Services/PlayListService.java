package com.webapp.Services;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import com.webapp.Beans.Playlist;
import com.webapp.Beans.Song;
import com.webapp.Dao.PlaylistDao;
import com.webapp.Exceptions.PlayListCreationException;

public class PlayListService {
      private final Connection connection;

      public PlayListService(Connection connection) {
            this.connection = connection;
      }

      public void create(int userId, String name, List<Integer> songs) throws PlayListCreationException {
            try {
                  PlaylistDao dao = new PlaylistDao(connection);

                  dao.addSongsToPlaylist(userId, name, songs);
            } catch (Exception e) {
                  throw new PlayListCreationException(e.getMessage());
            }
      }

      public List<Playlist> list(int userId) {
            return new PlaylistDao(connection).listAllPlaylists(userId);
      }

      public Playlist getPlaylist(int userId, int playlistId) {
            return new PlaylistDao(connection).getPlaylist(userId, playlistId);
      }

      public List<Song> getSongs(int userId, int playlistId) {
            return new PlaylistDao(connection).getSongsForPlaylist(userId, playlistId);
      }

      public List<Song> getSongsNotInPlaylist(int userId, int playlistId) {
            return new PlaylistDao(connection).getSongsNotContainedInPlaylist(userId, playlistId);
      }

      public int getPlaylistIdFromName(int userId, String name) throws SQLException {
            return new PlaylistDao(connection).getPlaylistIdFromName(userId, name);
      }
}
