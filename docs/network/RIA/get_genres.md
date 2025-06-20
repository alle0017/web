```mermaid
sequenceDiagram
    participant Router as get() (router.js)
    participant Http as HTTP
    participant Sender as Sender
    participant Filter as Filter
    participant Servlet as GetGenres (doGet)
    participant Service as SongService
    participant Dao as SongDao

    Router->>Http: XMLHttpRequest GET /app/get-genres
    Http->>Filter: TokenService.validateRequest()
    alt ok
        Filter->>Servlet: doPost(req,res)
        alt no exception
            Servlet->>Service: new SongService(connection).getAllGenres()
            Service->>Dao: getAllGenres()
            Dao->>Service: genres
            Service->>Servlet: genres
            Servlet->>Sender: new Sender(response).send(genres);
            Sender->>Http: JSON response
            Http->>Router: onload (callback)
        else exception 
            Servlet->>Http: 400
            Http->> Router: onerror(callback)
        end
    else ko
        Filter->>Http: 302 /login
        Http->>Router: 302 /login
    end
```