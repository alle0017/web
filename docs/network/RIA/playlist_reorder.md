```mermaid
sequenceDiagram
    participant Router as get() (router.js)
    participant Http as HTTP
    participant Filter as Filter
    participant Servlet as Reorder (doPost)
    participant Service as PlayListService.reorder
    participant Dao as PlaylistDao.changeUiOrder


    Router->>Http: XMLHttpRequest GET /app/reorder BODY (number[])
    Http->>Filter:TokenService().validateRequest()
    alt ok
        Filter->>Servlet: doGet(req, res)
        alt  is playlistId and songs valid
            Servlet->>Service: PlayListService.reorder(ctx.getUserId(), playlistId, songs)
            Service->>Dao: PlaylistDao.changeUiOrder(userId, playlistId, songs)
            Dao-->>Service: void
            Service-->>Servlet: void
            Servlet-->>Http: 200 
            Http->>Router: onload (callback)
        else
            Servlet ->> Http: 400
            Http->>Router: onerror (callback)
        end
    else ko
        Filter-->Http: 302 /login
    end
```