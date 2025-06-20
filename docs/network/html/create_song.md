```mermaid
sequenceDiagram
    participant Router as Song Creation Page (/app/create-song-page)
    participant Http as HTTP
    participant Sender as TemplateEngine
    participant Filter as Filter
    participant Servlet as CreateSong (doPost)
    participant UserDao as UserDao
    participant FSDao as FileSystemDao
    participant Service as SongService
    participant SongDao as SongDao
    participant Page as Home.html
    

    Router->>Http: /app/create-song
    Http->>Filter: TokenService.validateRequest()
    alt validation ok
        Filter->>Servlet: doPost(req, res)
        alt parameters check, username != null & no exceptions
            Servlet ->> UserDao: getUsername(userId)
            UserDao ->> Servlet: username
            
            Servlet->>FSDao: storeImage(username, albumName, albumImagePart)
            FSDao ->> Servlet: void
            Servlet->>FSDao: storeAudio>(username, songName, albumName, audioPart)
            FSDao ->> Servlet: void
            Servlet->>FSDao: getImageUrl(username, albumName, albumImagePart)
            FSDao ->> Servlet: albumImagePath
            Servlet->>FSDao: getAudioUrl(username, songName, albumName, audioPart)
            FSDao ->> Servlet: audioPath
            Servlet->>Service : create(userId, songName, artistName, date, albumName, genre, audioPath, albumImagePath)
            Service->>SongDao: create(userId, songName, artistName, date, albumName, genre, audioPath, albumImagePath)
            SongDao->>Service: void
            
            Service ->> Servlet: void
            Servlet ->> Page: forward app/home

        else username == null || UserNameNotFoundException
            Servlet->>Sender: TemplateEngine().get().render()
            Sender->>Http: Thymeleaf Template
            Http->>Router: app/home?error
        else wrong/null parameters or other exceptions
        Servlet->>Sender: TemplateEngine().get().render()
            Sender->>Http: Thymeleaf Template
            Http->>Router: /app/create-song-page?error
        end
    else validation ko
        Filter->>Http: /login
        Http->>Router: /login
    end
```