```mermaid
sequenceDiagram
    participant Router as Playlist Page (app/playlist)
    participant Http as HTTP    
    participant Sender as TemplateEngine
    participant Filter as Filter
    participant Servlet as ShowSong (doGet)
    participant Service as SongService
    participant Dao as SongDao

    Router->>Http: /app/show-song
    Http->>Filter: TokenService.validateRequest()
    alt validation ok
        Filter->>Servlet: doGet(req, res)
        Servlet->>Http: getParameter("songId")
        Http->>Servlet: songId
        alt valid parameter
            Servlet->>Service: getSongInfo(userId, songId)
            Service->>Dao: getSongIngo(userId, songId)
            Dao->>Service: song
            Service->>Servlet: song
            Servlet->>Service: getGenre(song.getGenre())
            Service->>Dao: getGenre(genre)
            Dao->>Service: genre
            Service->>Servlet: genre
            Servlet->>Sender: TemplateEngine().get().render()
            Sender->>Http: Thymeleaf Template
            Http->>Router: app/display-song
        else invalid parameter || exceptions
            Servlet->>Sender: TemplateEngine().get().render()
            Sender->>Http: Thymeleaf Template
            Http->>Router: app/display-song?error
        end

    else validation ko
        Filter->>Http: /login
        Http->>Router: /login
    end
```