## INDICE
* [database](#database)
* [ifml](#ifml)
  * [html](#html)
  * [ria](#ria)
* [classi](#classi)
  * [controller](#controller)
  * [servizi](#servizi)
  * [dao](#dao)
* [sequence diagrams](#sequence-diagram)
  * [autenticazione](#autenticazione)
  * [html](#html-1)
  * [ria](#ria-1)
* [server](#server) 
  * [Architettura](#architettura) 
  * [Token service](#tokenservice) 
  * [Token bucket service](#tokenbucketservice) 
  * [Template service](#templateservice) 
  * [Reader e Sender](#readersender) 
  * [FileSystem dao](#filesystemdao)
* [thymeleaf](#thymeleaf)
* [javascript](#javascript)

## DATABASE

![image of db](/img/db.png)

## IFML

### HTML

![image of db](/img/ifml.html.png)

### RIA

![image of db](/img/ifml.ria.png)

## CLASSI

### CONTROLLER

* **Login**

  * `doPost(HttpServletRequest req, HttpServletResponse res)`
* **Logout**

  * `doGet(HttpServletRequest req, HttpServletResponse res)`
* **Register**

  * `doPost(HttpServletRequest req, HttpServletResponse res)`
* **ListPlaylists**

  * `doGet(HttpServletRequest req, HttpServletResponse res)`
  * `doPost(HttpServletRequest req, HttpServletResponse res)`
* **ListSongs**

  * `doGet(HttpServletRequest req, HttpServletResponse res)`
* **Create**

  * `doPost(HttpServletRequest req, HttpServletResponse res)`
* **ShowSong**

  * `doGet(HttpServletRequest req, HttpServletResponse res)`
* **CreatePlaylist**

  * `doGet(HttpServletRequest req, HttpServletResponse res)`
* **CreateSong**

  * `doGet(HttpServletRequest req, HttpServletResponse res)`
* **Reorder** [Solo RIA]

  * `doPost(HttpServletRequest req, HttpServletResponse res)`

### SERVIZI

* **AuthService**

  * `autenticate(String username, String password)`
  * `register(String name, String surname, String username, String password)`
* **PlayListService**

  * `create(int userId, String name, List<Integer> songs)`
  * `list(int userId)`
  * `getSongs(int userId, int playlistId)`
  * `getSongsNotInPlaylist(int userId, int playlistId)`
  * `reorder(int userId, int playlistId, List<Integer> songs)` [Solo RIA]
* **SongService**

  * `create(int userId, String songName, String artistName, String date, String albumName, String genre, String audioPath, String albumImagePath)`
  * `getSongInfo(int userId, int songId)`
  * `getGenre(int genreId)`
  * `getAllSongsFromUser(int userId)`
  * `getAllGenres()`

### DAO

* **UserDao**

  * `login(String username, String password)`
  * `register(String name, String surname, String username, String password)`
  * `logout(int id)`
* **PlaylistDao**

  * `listAllPlaylists(int userId)`
  * `getPlaylist(int userId, int id)`
  * `getSongsForPlaylist(int userId, int playlistId)`
  * `getSongsNotContainedInPlaylist(int userId, int playlistId)`
  * `changeUiOrder(int userId, int playlistId, List<Integer> songs)` [Solo RIA]
  * `addSongsToPlaylist(int userId, String name, List<Integer> songs)`
* **SongDao**

  * `getSongInfo(int userId, int songId)`
  * `getAudioPath(int userId, int songId)`
  * `getSong(int userId, int songId)`
  * `isGenreValid(String genre)`
  * `getGenre(int genreId)`
  * `getAllGenres()`
  * `create(int userId, String songName, String artistName, String date, String albumName, String genre, String audioPath, String albumImagePath)`
  * `getAllSongsFromUser(int userId)`


## SEQUENCE DIAGRAM 

### Autenticazione 

#### login

![image of db](/img/auth_login_sequence.png)

#### logout

![image of db](/img/logout_sequence.png)

#### registrazione

![image of db](/img/user_registration.png)

### HTML

#### creazione di una playlist

![image of db](/img/create_playlist.png)

#### creazione di una canzone

![image of db](/img/song_creation_process.png)

#### visualizzazione delle canzoni in una playlist

![image of db](/img/playlist_song_retrieval.png)

#### visualizzazione di tutte le playlist di un utente

![image of db](/img/playlist_retrieval.png)

#### visualizzazione del dettaglio di una canzone

![image of db](/img/show_song_flow.png)

### RIA

#### creazione di una playlist

![image of db](/img/ria/create_playlist_sequence.png)

#### creazione di una canzone

![image of db](/img/ria/)

#### visualizzazione delle canzoni in una playlist

![image of db](/img/ria/playlist_song_list.png)

#### visualizzazione di tutte le playlist di un utente

![image of db](/img/ria/playlist_retrieval.png)

#### visualizzazione del dettaglio di una canzone

![image of db](/img/ria/)

#### visualizzazione di tutte le canzoni disponibili

![image](/img/available_songs_list.png)


#### ordinamento di una playlist

## SERVER

### Architettura

Per il server, abbiamo preferito, rispetto alla struttura proposta in aula,
un'architettura basata su più componenti, che uniti insieme pensiamo ci
permettano di gestire al meglio un'applicazione complessa. I componenti che
compongono le nostre servlet sono:

- Controller: classi che estendono la classe base `HttpServlet` di `jakarta`.
  Esse sono incaricate di implementare la validazione dei parametri e la
  navigazione (nel caso essa sia necessaria attraverso `thymeleaf`). I
  controller che poi necessitano di accedere al db per implementare le loro
  funzionalità estendono la classe base `DataBaseServlet`, la quale contiene
  metodi di utilità per la creazione e il rilascio della connessione, e ne
  gestisce il ciclo di vita, attraverso l'implementazione del metodo `destroy`.
  Queste classi sono le uniche che possono implementare logica di rete, come l'invio di errori, di template o di dati in formato json.
- Servizio: i servizi sono delle classi di utilità che si occupano delle
  operazione logiche sull'informazione. Normalmente, vista la poca complessità
  delle operazioni richieste, esse si riducono ad essere delle semplici chiamate
  ai DAO. I servizi, per garantire thread-safety, sono istanziati uno per
  richiesta. In questa categoria ricadono anche alcuni servizi che preferiamo
  aporofondire in seguito.
- DAO: i dao da noi pensati sono oggetti che permettono azioni di
  memorizzazione/recupero dei dati. In esso abbiamo incluso tutti gli oggetti
  che permettono l'accesso al database e l'oggetto `FileSystemDao`, il quale
  permette il salvataggio di file multimediali nel filesystem.

### TokenService

la classe `TokenService` è una classe di utilità da noi creata per implementare
un servizio di salvataggio dell'identità dell'utente. Essa viene gestita nel
seguente modo:

- quando l'utente esegue il login, viene salvato all'interno della sessione, il
  suo id, unico dato necessario per eseguire le operazioni sul server. Oltre a
  ciò, gli viene assegnato un cookie, con `TTL` molto lungo (un anno per ora) e
  con il flag `HttpOnly` (per evitare che altre applicazioni che usano js lato
  client possano recuperare i dati contenuti in esso). Questo cookie contiene
  l'id dell'utente, criptato in maniera molto primitiva (da ritenersi come un
  placeholder, che, se mandato in produzione, verrebbe sostituito con un metodo
  più sicuro).
- ogni volta che una richiesta viene inviata, il filtro `AuthService` verifica
  che la sessione contiene un'id, altrimenti reindirizza l'utente al login. Se,
  però, la sessione non contiene l'id, ma l'utente possiede un cookie valido, da
  li viene estratto l'id che poi verrà messo nella sessione, di fatto
  implementando una sessione estesa. Questo duplice metodo di conservazione
  dell'id ci permette di avere una sessione di lunghezza normale, che quindi
  prenderà solo lo spazio necessario, ma l'utente rimarrà registrato ugualmente.
- quando l'utente esegue il logout, il cookie viene eliminato e la sua sessione
  viene pulita.

### TokenBucketService

La classe `TokenBucketService` è stata una necessità sorta leggendo la
documentazione di oracle riguardo le connessioni a database. Esse, infatti, non
risultano thread-safe (non si può usare la stessa connessione per ogni servlet),
e la creazione di multiple connessioni risulta essere troppo pesante. La nostra
soluzione è stata, quindi, implementare un servizio basato sul pattern
[Token bucket](https://it.wikipedia.org/wiki/Token_bucket), il quale crea
connessioni se necessario. Quando una connessione viene rilasciata, con
l'apposito metodo, essa viene messa in una lista che, periodicamente, un thread
controlla. Se il `TTL` della connessione è scaduto, il thread la elimina dalla
lista, rendendola disponibile al garbage collector di java. Viceversa, se una
connessione viene richiesta prima della sua scadenza, essa viene rimossa dalla
lista, consentendone il riutilizzo sicuro. Questo servizio viene poi utilizzato
dalla servlet astratta `DataBaseServlet`, la quale implementa due metodi per
poter ottenere ed eliminare la connessione. Questa servlet implementa, inoltre,
il metodo `destroy`, ereditato dalla servlet base, con la quale svolgiamo le
operazioni di disconnessione dal database e terminazione del processo di
clean-up.

### TemplateService

Il template service è una classe di utilità da noi utilizzata per operazioni di "templating", ovvero conversione in html, dei dati. Ciò è stato fatto, come per i Dao, per disaccoppiare il meccanismo di rappresentazione grafica dall'attuale servlet. Nel dettaglio, questa classe è una classe singleton inizializzata a partire dal contesto della servlet, richiesto ogni volta nella quale tale classe viene utilizzata. Nel pratico, essa espone un solo metodo, che accetta come parametri:
- il nome del file, relativamente alla cartella `WEB-INF/pages` e si aspetta che l'effettivo file ricercato sia un file con estensione `.html`. 
- la servlet request e response per poter elaborare il template attraverso il motore thymeleaf
- una mappa che ha come chiave una stringa e come valore un oggetto, la quale viene usata internamente per generare i parametri passati al motore thymeleaf per renderizzare la pagina

### Reader/Sender

Queste due classi sono classi di utilità usate solo nell'applicazione RIA per gestire l'invio e la ricezione  di dati attraverso l'utilizzo del formato json. Esattamente come per thymeleaf, anche queste due classi sono state create per disaccoppiare il metodo con cui riceviamo/inviamo dati dalla servlet

### FileSystemDao

Questo Dao si distingue dagli altri in quanto non comunica direttamente con il database, ma con il filesystem. 
In esso noi abbiamo deciso di archiviare i file multimediali (foto e video), caricati dagli utenti. La nostra idea,
nel non caricare file blob direttamente nel database, è stata guidata principalmente dal limite imposto da alcuni database (come mysql), nella grandezza massima di tali file. Per archiviare tali dati nel filesystem, la nostra decisione è stata di sfruttare un path del tipo &lt;user-id>/&lt;file-name>, il che, idealmente, ci permette di eseguire query al file system più efficienti (per via della minore dimensione della cartella in cui cercare) e maggiore sicurezza, in quanto l'utente non dovrebbe avere accesso agli id degli altri utenti, avendo visibilità solo dei propri upload.

## JAVASCRIPT

Per l'applicazione RIA abbiamo scelto un'approccio più articolato, basato sui moduli introdotti nella specifica ECMAScript 2015. In particolare, abbiamo diviso i moduli in due macrocategorie

### Router

il router è un modulo che esporta tutte le funzioni di utilità per chiamare le nostre Servlet java e per popolare 
con i dati le nostre pagine. Le due funzioni più importanti sono: 
- `get`, la quale accetta in ingresso un URL, una funzione di callback in caso di esito positivo e una in caso di esito negativo. Essa ci permette di fare chiamate GET, utilizzando un oggetto XMLHttpRequest.
- `post`, la quale accetta in ingresso un URL, un oggetto per il body, una funzione di callback in caso di esito positivo e una in caso di esito negativo. Dualmente, questa funzione esegue chiamate post verso il server

### Templating 

Osservando il metodo visto a lezione per il templating dell'applicazione RIA, abbiamo notato due criticità, per le
quali abbiamo scelto di distanziarcene:
- Suscettibilità a modifiche dell'html: abbiamo notato che era estremamente facile accedere a parti dell'app
magari precluse o nascoste, permettendo l'invio di dati che il server avrebbe dovuto sanificare con maggiore
rigore.
- Caricamento iniziale maggiore: avendo più html nella pagina, il risultato è un overhead maggiore all'inizio 
del caricamento, andando ad aumentare il tempo iniziale di visualizzazione. 
> Sappiamo che la mole dell'applicazione da noi creata è troppo piccola per notare questo dettaglio, ma ci tenevamo a spiegare le nostre scelte, prese anche in termini di scalabilità.

Per questo motivo abbiamo scelto un metodo più orientato a javascript. In particolare, il fuulcro della nostra app è la funzione `element`. Essa accetta come parametri il nome di un tag html e un oggetto, contenente metodi e attributi che verranno assegnati al nodo generato, e uno speciale attributo children, un array di `Element` che viene usato per popolare il nodo appena generato. Essa non è solo un wrapper attorno al metodo `document.createElement`, besì sfrutta una mappa javascript in cui inserisce il primo nodo generato dalla funzione createElement, dopodichè, anziche crearne di nuovi, clona attraverso il metodo `cloneNode` il nodo originale e ne rimuove tutti gli attributi. In questo modo abbiamo un metodo effeciente di creare elementi in maniera semplice. Nelm progetto, ogni pagina viene generata da una funzione, che popola questo template con i valori ottenuti dal server. Per ottenere maggiore efficienza, le pagine non vengono generate ogni volta da capo, bensi abbiamo usato delle IIFE che ritornano delle funzioni. Nel body della IIFE abbiamo generato il contenuto statico della pagina, il quale rimane nella closure della funzione ritornata. 


