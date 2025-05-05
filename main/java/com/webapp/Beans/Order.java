package com.webapp.Beans;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Order {
      @JsonProperty("id")
      private final int songId;
      @JsonProperty("order")
      private final int order;

      @JsonCreator
      public Order(
            @JsonProperty("id") int songId,
            @JsonProperty("order") int order
      ) {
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
