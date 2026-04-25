package com.webapp.Beans;

import java.util.Date;

public class Song {
      private int id;
      private String name;
      private String audioPath;
      private int userId;
      private String albumName;
      private String artist;
      private Date publication;
      private String cover;
      private int genre;

      public Song() {}

      public Song(int id, String name, String audioPath, int userId, String albumName, String artist, Date publication, String cover, int genre) {
            this.id = id;
            this.name = name;
            this.audioPath = audioPath;
            this.userId = userId;
            this.albumName = albumName;
            this.artist = artist;
            this.publication = publication;
            this.cover = cover;
            this.genre = genre;
      }

      public int getId() {
            return id;
      }

      public String getName() {
            return name;
      }

      public String getAudioPath() {
            return audioPath;
      }

      public int getUserId() {
            return userId;
      }

      public String getAlbumName() {
            return albumName;
      }

      public String getArtist() {
            return artist;
      }

      public Date getPublication() {
            return publication;
      }

      public String getCover() {
            return cover;
      }

      public int getGenre() {
            return genre;
      }

      // Setters with Song as return type (for chaining)
      public Song setId(int id) {
            this.id = id;
            return this;
      }

      public Song setName(String name) {
            this.name = name;
            return this;
      }

      public Song setAudioPath(String audioPath) {
            this.audioPath = audioPath;
            return this;
      }

      public Song setUserId(int userId) {
            this.userId = userId;
            return this;
      }

      public Song setAlbumName(String albumName) {
            this.albumName = albumName;
            return this;
      }

      public Song setArtist(String artist) {
            this.artist = artist;
            return this;
      }

      public Song setPublication(Date publication) {
            this.publication = publication;
            return this;
      }

      public Song setCover(String cover) {
            this.cover = cover;
            return this;
      }

      public Song setGenre(int genre) {
            this.genre = genre;
            return this;
      }
}
