```mermaid
sequenceDiagram
    participant Router as post() (router.js)
    participant Http as HTTP
    participant Filter as Filter
    participant Servlet as ShowSong (doGet)
    participant Service as SongService
    participant Dao as SongDao

    Router->>Http: XMLHttpRequest POST /app/create-playlist
    Http->>Filter: TokenService().validateRequest()
    alt ok
    	Filter->>Servlet: doPost(req, res)
        alt is playlistId and songId valid
            Servlet->>Service: PlayListService.create(ctx.getUserId(), playlistName, songIds)
            Service->>Dao: PlaylistDao.addSongsToPlaylist(userId, name, songIds)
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