package com.webapp.Services;

import java.sql.Connection;
import java.sql.SQLException;

import com.webapp.Beans.Song;
import com.webapp.Dao.SongDao;
import com.webapp.Exceptions.DataBaseProcessingException;
import com.webapp.Exceptions.SongNotFoundException;

public class SongService {
	private final Connection connection;
	
	public SongService(Connection connection) {
		this.connection = connection;
	}
	
	/**
	 * Returns the infos of requested user Song
	 * @param userId
	 * @param songId
	 * @return requested song
	 * @throws DataBaseProcessingException SongNotFoundException
	 */
	public Song getSongInfo(int userId, int songId) throws Exception{
		SongDao songDao = new SongDao(connection);
		Song song = null;
		try {
			song = songDao.getSongInfo(userId, songId);
		}
		catch (SQLException e){
			e.printStackTrace();
			throw new DataBaseProcessingException(e);
		}
		if(song == null) {
			throw new SongNotFoundException();
		}
		return song;
	}
		
	/**
	 * Returns audio file of selected song
	 * @param userId
	 * @param songId
	 * @return
	 * @throws Exception
	 */
	public String getAudio(int userId, int songId) throws Exception{
		SongDao songDao = new SongDao(connection);
		String audioPath = null;
		try {
			audioPath = songDao.getAudioPath(userId, songId);
			
		}
		catch (SQLException e){
			e.printStackTrace();
			throw new DataBaseProcessingException(e);
		}
		if (audioPath == null) {
			throw new SongNotFoundException();
		}
		return audioPath;
	}
		
	//get all songs from user
	
	//create song
	
	
	
	
	

}
