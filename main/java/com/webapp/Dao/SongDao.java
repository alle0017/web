package com.webapp.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.webapp.Beans.Song;

import jakarta.servlet.http.Part;

public class SongDao {
	public static final String getSongInfo = "SELECT name, album_name, artist, pubblication, cover, genre "
			+ "FROM song "
			+ "WHERE user_id = ? AND id = ?";
	public static final String getSongsFromUser = "";

	public static final String getAudioPath = "SELECT audio_path "
			+ "FROM song "
			+ "WHERE user_id = ? AND id = ?";

	public static final String create = "";

	private final Connection connection;

	public SongDao(Connection connection) {
		this.connection = connection;
	}

	public Song getSongInfo(int userId, int songId) throws SQLException {
		Song song = null;
		PreparedStatement query;

		query = connection.prepareStatement(getSongInfo);
		query.setInt(1, userId);
		// query.setString(2, songName);
		ResultSet queryResult = query.executeQuery();

		if (!queryResult.isBeforeFirst()) {// result empty (song doesn't exist)
			query.close();
			return null;
		} else {
			song = new Song();
			queryResult.next();

			// song.setName(songName);
			song.setAlbumName(queryResult.getString("album_name"));
			song.setArtist(queryResult.getString("artist_name"));
			song.setPublication(queryResult.getDate("pubblication"));
			song.setCover(queryResult.getString("cover"));
			song.setGenre(queryResult.getInt("genre"));

			return song;
		}

	}

	public String getAudioPath(int userId, int songId) throws SQLException {
		String audioPath = null;
		PreparedStatement query;

		query = connection.prepareStatement(getAudioPath);
		query.setInt(1, userId);
		query.setInt(2, songId);
		ResultSet queryResult = query.executeQuery();

		if (!queryResult.isBeforeFirst()) {// result empty (song doesn't exist)
			query.close();
			return null;
		} else {
			queryResult.next();
			audioPath = queryResult.getString("audio_path");
			return audioPath;
		}

	}

	public Part getSong(int userId, int songId) {
		Part audio = null;
		FileSystemDao fileSystemDao = new FileSystemDao();
		return null;
	}

}
