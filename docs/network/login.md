```mermaid
sequenceDiagram
    participant Router as post() (router.js)
    participant Http as HTTP
    participant Servlet as Login (doPost)
    participant Service as AuthService.autenticate
    participant Dao as UserDao.login
    participant Token as TokenService.createToken

    Router->>Http: XMLHttpRequest POST /auth/login
    Http->>Servlet: doPost(request, response)
    alt valid parameters
        Servlet->>Service: AuthService.autenticate(username, password)
        Service->>Dao: UserDao.login(username, password)
        Dao-->>Service: User
        Service-->>Servlet: User
        Servlet->>Token: TokenService.createToken(request, response, user.id)
        Token-->>Servlet: (set cookie)
        Servlet->>Http: redirect /app/home
        Http->>Router: onload (callback)
    else invalid parameters
        Servlet->>Http: redirect /login?error=Incorrect arguments
        Http->>Router: onerror (callback)
    end
```