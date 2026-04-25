```mermaid
sequenceDiagram
    participant Router as post() (router.js)
    participant Http as HTTP
    participant Servlet as Register (doPost)
    participant Service as AuthService.register
    participant Dao as UserDao.register
    participant Token as TokenService.createToken

    Router->>Http: XMLHttpRequest POST /auth/Register
    Http->>Servlet: doPost(request, response)
    alt valid parameters
        Servlet->>Service: AuthService.register(name, surname, username, password)
        Service->>Dao: UserDao.register(name, surname, username, password)
        Dao-->>Service: User
        Service-->>Servlet: User
        Servlet->>Token: TokenService.createToken(request, response, user.id)
        Token-->>Servlet: (set cookie)
        Servlet->>Http: forward /app/home
        Http->>Router: onload (callback)
    else invalid parameters
        Servlet->>Http: redirect /login?error=Incorrect arguments
        Http->>Router: onerror (callback)
    end
```