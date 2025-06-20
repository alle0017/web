```mermaid
sequenceDiagram
    participant Router as get() (router.js)
    participant Http as HTTP
    participant Filter as Filter
    participant Sender as Sender
    participant Servlet as ListPlaylists (doGet)
    participant Service as PlayListService
    participant Dao as PlaylistDao

    Router->>Http: XMLHttpRequest GET /app/list-playlist
    Http->>Filter: TokenService.validateRequest()
    alt ok
        Filter->>Servlet: doGet(req, res)
        Servlet->>Service: new PlayListService(connection).list(ctx.getUserId())
        Service->>Dao: PlaylistDao.listAllPlaylists(userId)
        Dao-->>Service: List<Playlist>
        Service-->>Servlet: List<Playlist>
        Servlet->>Sender: new Sender(res).send(playlists)
        Sender->>Http: JSON response
        Http->>Router: onload (callback)
    else ko
        Filter->>Http: 302 /login
        Http->>Router: 302 /login
    end
```