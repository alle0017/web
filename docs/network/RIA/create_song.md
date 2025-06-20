``` mermaid
sequenceDiagram
    participant Router as post() (router.js)
    participant Http as HTTP
    participant Filter as Filter
    participant Sender as Sender
    participant Servlet as CreateSong (doPost)
    participant UserDao as UserDao
    participant FSDao as FileSystemDao
    participant Service as SongService
    participant SongDao as SongDao

    Router->>Http: XMLHttpRequest POST /app/create-song
    Http->>Filter: TokenService.validateRequest()
    alt ok
        Filter->>Servlet: doGet(req, res)
        alt no exceptions 
        Servlet->>UserDao: new UserDao(connection).getUsername(ctx.getUserId());
        UserDao->>Servlet: username

        Servlet->>FSDao: fileSystemDao.storeImage(username, albumName, albumImagePart)
        Servlet->>FSDao: fileSystemDao.getImageUrl(request.getContextPath(), username, albumName, albumImagePart);
        FSDao->>Servlet: albumImagePath
        
        Servlet->>FSDao: fileSystemDao.storeAudio(username, songName, albumName, audioPart)
        Servlet->>FSDao: fileSystemDao.getAudioUrl(request.getContextPath(), username, songName, albumName, audioPart)
        FSDao->>Servlet: audioPath
        
        Servlet->>Service: new SongService(connection).create(ctx.getUserId(), [all song parameters])
        Service->>SongDao: isGenreValid(genre)
        
        SongDao->>Service: true
        Service->>SongDao: create([all song parameters])
        SongDao->>Service: void
        Service->>Servlet: void
        Servlet->>Http: 200
        Http->>Router: onload (callback)
        else exceptions 
            Servlet->>Http: 400
            Http->>Router: onerror (callback)
        end 
    else ko
        Filter->>Http: 302 /login
        Http->>Router: 302 /login
    end
```