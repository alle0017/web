```mermaid
sequenceDiagram
    participant Router as get() (router.js)
    participant Http as HTTP
    participant Filter as Filter
    participant Sender as Sender
    participant Servlet as ListSongs (doGet)
    participant Service as PlayListService
    participant Dao as PlaylistDao

    Router->>Http: XMLHttpRequest GET /app/list-playlist-song?playlistId=<number>
    Http->>Filter:TokenService().validateRequest()
    alt ok
        Filter->>Servlet: doGet(req, res)
        alt is valid playlistId
            Servlet->>Service: PlayListService.getSongs(ctx.getUserId(), playlistId)
            Service->>Dao: PlaylistDao.getSongsForPlaylist(userId, playlistId)
            Dao-->>Service: List<Song>
            Service-->>Servlet: List<Song>
            Servlet->>Sender: Sender.send(songs)
            Sender->>Http: JSON response
            Http->>Router: onload (callback)
        else
            Servlet ->> Http: 400
            Http->>Router: onerror (callback)
        end
    else ko
        Filter-->Http: 302 /login
    end
```