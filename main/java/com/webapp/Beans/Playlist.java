package com.webapp.Beans;

public class Playlist {
      private int id;
      private int userId;
      private String name;

      public int getId() {
            return id;
      }
      public String getName() {
            return name;
      }
      public int getUserId() {
            return userId;
      }
      public Playlist setId(int id) {
            this.id = id;
            return this;
      }
      public Playlist setName(String name) {
            this.name = name;
            return this;
      }
      public Playlist setUserId(int userId) {
            this.userId = userId;
            return this;
      }     
}
