sequenceDiagram
    participant Router as get() (router.js)
    participant Http as HTTP
    participant Sender as Sender
    participant Servlet as ListSongs (doGet)
    participant Service as PlayListService
    participant Dao as PlaylistDao

    Router->>Http: XMLHttpRequest GET /app/list-playlist-song?playlistId=...
    Http->>Servlet: doGet(req, res)
    alt is valid playlistId
        Servlet->>Service: PlayListService.getSongs(ctx.getUserId(), playlistId)
        Service->>Dao: PlaylistDao.getSongsForPlaylist(userId, playlistId)
        Dao-->>Service: List<Song>
        Service-->>Servlet: List<Song>
        Servlet->>Sender: Sender.send(songs)
        Sender->>Http: JSON response
        Http->>Router: onload (callback)
    else
        Servlet ->> Http: 404
        Http->>Router: onerror (callback)
    end