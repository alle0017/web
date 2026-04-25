package com.webapp.Beans;

import java.sql.Date;

public class Playlist {
      private int id;
      private int userId;
      private String name;
      private Date date;

      public int getId() {
            return id;
      }

      public String getName() {
            return name;
      }

      public int getUserId() {
            return userId;
      }

      public Date getDate() {
            return date;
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

      public Playlist setDate(Date date) {
            this.date = date;
            return this;
      }
}
