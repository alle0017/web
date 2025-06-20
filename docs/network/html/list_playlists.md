```mermaid
sequenceDiagram
    participant Router as (/login or navbar)
    participant Http as HTTP
    participant Filter as Filter
    participant Sender as TemplateEngine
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
        Servlet->>Sender: TemplateEngine().get().render()
        Sender->>Http: Thymeleaf template
        Http->>Router: /app/playlist
    else ko
        Filter->>Http: /login
        Http->>Router: /login
    end
```