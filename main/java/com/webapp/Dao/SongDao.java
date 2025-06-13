package com.webapp.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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

	public static final String getGenre = "SELECT name "
	        + "FROM genre_type "
	        + "WHERE name = ?";
	
	public static final String getAllGenres = "Select name "
			+ "FROM genre_type";

	public static final String createSong = "INSERT INTO song (name, audio_path, user_id, album_name, artist, publication, cover, genre)\n"
	        + "VALUES (?,?,?,?,?,?,?,?)";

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

	public boolean isGenreValid(String genre) throws SQLException{
	    PreparedStatement query;
        query = connection.prepareStatement(getGenre);
        query.setString(1,genre);
        ResultSet result = query.executeQuery();

        //if result contains a value, genre is correct
        if(!result.isBeforeFirst()) {
            query.close();
            return true;
        }
        //if it isn't, return false
        query.close();
        return false;
	}
	
	public List<String> getAllGenres() throws SQLException{
		List<String> genres = new ArrayList<>();
		PreparedStatement query;
		query = connection.prepareStatement(getAllGenres);
		ResultSet result = query.executeQuery();
		
		while(result.next()) {
			genres.add(result.getString("name"));
		}
		return genres;
	}

	public void create(int userId, String songName, String artistName, String date,
            String albumName, String genre, String audioPath, String albumImagePath) throws SQLException{
	    PreparedStatement query;
	    query = connection.prepareStatement(createSong);
	    query.setString(1,songName);
	    query.setString(2, audioPath);
	    query.setInt(3, userId);
	    query.setString(4, albumName);
	    query.setString(5, artistName);
	    query.setDate(6,java.sql.Date.valueOf(date));
	    query.setString(7, albumImagePath);
	    query.setString(8, genre);

	    query.executeUpdate();
	    query.close();
	    return;
    }
}
