package com.webapp.Services;
import java.io.InputStream;
import java.sql.Connection;
import java.util.*;
import java.util.stream.*;

import com.fasterxml.jackson.databind.*;
import com.webapp.Beans.*;
import com.webapp.Dao.PlaylistDao;
import com.webapp.Exceptions.*;

public class PlayListService {
      private final Connection connection;

      public PlayListService( Connection connection ) {
            this.connection = connection;
      }

      public void create( int userId, String name, InputStream stream ) throws PlayListCreationException {
            ObjectMapper mapper = new ObjectMapper();
            try {
                  List<Song> songs = mapper.readValue(stream, mapper.getTypeFactory().constructCollectionType(List.class, Song.class));

                  for (Song song: songs) {
                        if (song.getUserId() != userId) {
                              throw new ParameterValidationException("songs list");
                        }
                  }

                  PlaylistDao dao = new PlaylistDao(connection);

                  dao.createPlaylistWithSongs(userId, name, songs);
            } catch (Exception e) {
                  throw new PlayListCreationException(e.getMessage());
            }
      }

      public List<Playlist> list( int userId ){
            return new PlaylistDao(connection).listAllPlaylists(userId);
      }

      public List<Song> get( int playlistId ){
            return new PlaylistDao(connection).getSongsForPlaylist(playlistId);
      }

      public boolean userHasPlayList(int playlistId, int userId) {
            return new PlaylistDao(connection).isUserOwnerOf(userId, playlistId);
      }

      public void reorder(int playlistId, InputStream stream) throws PlayListOrderingException {
            ObjectMapper mapper = new ObjectMapper();
            try {
                  List<Order> songs = mapper.readValue(stream, mapper.getTypeFactory().constructCollectionType(List.class, Order.class));
                  PlaylistDao dao = new PlaylistDao(connection);
                  List<Integer> validSongIds = dao
                        .getSongsForPlaylist(playlistId)
                        .stream()
                        .map( song -> (Integer)song.getId() )
                        .collect(Collectors.toList());
                  
                  for (Order song: songs) {
                        if (!validSongIds.contains(song.getSongId())) {
                              throw new ParameterValidationException("ordered songs");
                        }
                  }

                  dao.changeUiOrder(playlistId, songs);
            } catch (Exception e) {
                  throw new PlayListOrderingException();
            }
      }
}

