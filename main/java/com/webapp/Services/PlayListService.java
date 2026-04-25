package com.webapp.Services;

import java.sql.Connection;
import java.util.*;

import com.webapp.Beans.*;
import com.webapp.Dao.PlaylistDao;
import com.webapp.Exceptions.*;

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

      public List<Song> getSongs(int userId, int playlistId) {
            return new PlaylistDao(connection).getSongsForPlaylist(userId, playlistId);
      }

      public List<Song> getSongsNotInPlaylist(int userId, int playlistId) {
            return new PlaylistDao(connection).getSongsNotContainedInPlaylist(userId, playlistId);
      }

      public void reorder(int userId, int playlistId, List<Integer> songs) throws PlayListOrderingException {
            try {
                  PlaylistDao dao = new PlaylistDao(connection);
                  dao.changeUiOrder(userId, playlistId, songs);
            } catch (Exception e) {
                  throw new PlayListOrderingException();
            }
      }
}
