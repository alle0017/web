```mermaid
sequenceDiagram
    participant Router as Home Page (/app/home)
    participant Http as HTTP
    participant Sender as TemplateEngine
    participant Filter as Filter
    participant Servlet as ListSongs (doGet)
    participant Service as PlayListService
    participant Dao as PlaylistDao

    Router->>Http: XMLHttpRequest GET /app/list-playlist-song?playlistId=<number>&index=<number>
    Http->>Filter: TokenService.validateRequest()
    alt ok
        Filter->>Servlet: doGet(req, res)
        alt is valid playlistId
            Servlet->>Service: PlayListService.getSongs(ctx.getUserId(), playlistId)
            Service->>Dao: PlaylistDao.getSongsForPlaylist(userId, playlistId)
            Dao-->>Service: List<Song>
            Service-->>Servlet: List<Song>
            Servlet->>Sender: Sender.send(songs)
            Sender->>Http: Thymeleaf Template
            Http->>Router: /app/list-playlist-song
        else index == null || playlistId = null || playlistId is not number
            Servlet ->> Http: 400
            Http->>Router: 400
        end
    else ko
        Filter->>Http: /login
        Http->>Router: /login
    end
```