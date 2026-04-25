```mermaid
sequenceDiagram
    participant Router as get() (router.js)
    participant Http as HTTP
    participant Servlet as Logout (doGet)
    participant Token as TokenService.deleteToken

    Router->>Http: XMLHttpRequest GET /app/logout
    Http->>Servlet: doGet(request, response)
    alt tokenService.validateRequest(request)
        Servlet->>Token: TokenService.deleteToken(request, response)
        Token-->>Servlet: (remove cookie)
    end
    Servlet->>Http: forward /login
    Http->>Router: onload (callback)
```