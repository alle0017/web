```mermaid
sequenceDiagram
    participant Router as post() (router.js)
    participant Http as HTTP
    participant Filter as Filter
    participant Sender as Sender
    participant Servlet as ShowSong (doGet)
    participant Service as SongService
    participant Dao as SongDao

    Router->>Http: XMLHttpRequest GET /app/show-song?songId=<number>
    Http->>Filter:TokenService().validateRequest()
    alt ok
    	Filter->>Servlet: doPost(req, res)
        alt is songId valid && no exceptions
            Servlet->>Service: new SongService(connection).getSongInfo(ctx.getUserId(), songId)
            Service->>Dao: getSongInfo(userId, songId)
            Dao->>Service: song
            Service->>Servlet: song
            Servlet->>Service: new SongService(connection).getGenre(song.getGenre())
            Service->>Dao: getGenre(genreId)
            Dao->>Service: genre
            Service->>Servlet: genre
            Servlet->>Sender: new Sender(response).send(data)
            Sender->>Http: JSON response
            Http->>Router: onload (callback)
        else
            Servlet ->> Http: 400
            Http->>Router: onerror (callback)
        end
    else ko
        Filter-->Http: 302 /login
        Http-->Router: 302 /login
    end
```