sequenceDiagram
    participant Router as post() (router.js)
    participant Http as HTTP
    participant Servlet as Reorder (doPost)
    participant Service as PlayListService.reorder
    participant Dao as PlaylistDao.changeUiOrder

    Router->>Http: XMLHttpRequest POST /app/reorder
    Http->>Servlet: doPost(req, res)
    alt  is playlistId and songs valid
        Servlet->>Service: PlayListService.reorder(ctx.getUserId(), playlistId, songs)
        Service->>Dao: PlaylistDao.changeUiOrder(userId, playlistId, songs)
        Dao-->>Service: void
        Service-->>Servlet: void
        Servlet-->>Http: 200 
        Http->>Router: onload (callback)
    else
        Servlet ->> Http: 404
        Http->>Router: onerror (callback)
    end