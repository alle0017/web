sequenceDiagram
    participant Router as  page (/app/create)
    participant Http as HTTP
    participant Servlet as Create (doPost)
    participant Service as PlayListService.create
    participant Dao as PlaylistDao.addSongsToPlaylist

    Router->>Http: /app/create-playlist
    Http->>Servlet: doPost(req, res)
    alt is playlistId and songId valid
    Servlet->>Service: PlayListService.create(ctx.getUserId(), playlistName, songIds)
    Service->>Dao: PlaylistDao.addSongsToPlaylist(userId, name, songIds)
    Dao-->>Service: void
    Service-->>Servlet: void
    Servlet-->>Http: 303 /app/home
    else
        Servlet ->> Http: 400
    end