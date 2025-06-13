sequenceDiagram
    participant Router as get() (router.js)
    participant Http as HTTP
    participant Sender as Sender.send
    participant Servlet as AvailableSongs
    participant Service as PlayListService.getSongsNotInPlaylist
    participant Dao as PlaylistDao.getSongsNotContainedInPlaylist

    Router->>Http: XMLHttpRequest GET /app/list-available-song?playlistId=...
    Http->>Servlet: doGet(req, res)
    alt is playlistId valid
    Servlet->>Service: PlayListService.getSongsNotInPlaylist(ctx.getUserId(), playlistId)
    Service->>Dao: PlaylistDao.getSongsNotContainedInPlaylist(userId, playlistId)
    Dao-->>Service: List<Song>
    Service-->>Servlet: List<Song>
    Servlet->>Sender: Sender.send(songs)
    Sender->>Http: JSON response
    Http->>Router: onload (callback)
    else
        Servlet ->> Http: 404
        Http->>Router: onerror (callback)
    end