package com.webapp.Beans;

public class Order {
      private final int songId;
      private final int order;

      public Order(
                  int songId,
                  int order) {
            this.order = order;
            this.songId = songId;
      }

      public int getOrder() {
            return order;
      }

      public int getSongId() {
            return songId;
      }
}
