## INDICE

- [server](#server) 
      - [Architettura](#architettura)
      - [Token service](#tokenservice)
      - [Token bucket service](#tokenbucketservice)
      - [Template service](#templateservice)
      - [Reader e Sender](#readersender)
      - [FileSystem dao](#filesystemdao)
- [thymeleaf](#thymeleaf)
- [javascript](#javascript)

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

la classe `TokenService` è una classe di utilità da noi creata per implementare un servizio di salvataggio dell'identità dell'utente. Essa viene gestita nel seguente modo:
 - quando l'utente esegue il login, viene salvato all'interno della sessione, il suo id, unico dato necessario per eseguire le operazioni sul server. Oltre a ciò, gli viene assegnato un cookie, con `TTL` molto lungo (un anno per ora) e con il flag `HttpOnly` (per evitare che altre applicazioni che usano js lato client possano recuperare i dati contenuti in esso). Questo cookie contiene l'id dell'utente, criptato in maniera molto primitiva (da ritenersi come un placeholder, che, se mandato in produzione, verrebbe sostituito con un metodo più sicuro). 
 - ogni volta che una richiesta viene inviata, il filtro `AuthService` verifica che la sessione contiene un'id, altrimenti reindirizza l'utente al login. Se, però, la sessione non contiene l'id, ma l'utente possiede un cookie valido, da li viene estratto l'id che poi verrà messo nella sessione, di fatto implementando una sessione estesa. Questo duplice metodo di conservazione dell'id ci permette di avere una sessione di lunghezza normale, che quindi prenderà solo lo spazio necessario, ma l'utente rimarrà registrato ugualmente. 
 - quando l'utente esegue il logout, il cookie viene eliminato e la sua sessione viene pulita.


### TokenBucketService

La classe `TokenBucketService` è stata una necessità sorta leggendo la documentazione di oracle riguardo le connessioni a database. Esse, infatti, non risultano thread-safe (non si può usare la stessa connessione per ogni servlet), e la creazione di multiple connessioni risulta essere troppo pesante. La nostra soluzione è stata, quindi, implementare un servizio basato sul pattern [Token bucket](https://it.wikipedia.org/wiki/Token_bucket), il quale crea connessioni se necessario. Quando una connessione viene rilasciata, con l'apposito metodo, essa viene messa in una lista che, periodicamente, un thread controlla. Se il `TTL` della connessione è scaduto, il thread la elimina dalla lista, rendendola disponibile al garbage collector di java. Viceversa, se una connessione viene richiesta prima della sua scadenza, essa viene rimossa dalla lista, consentendone il riutilizzo sicuro.

### TemplateService

### Reader/Sender

### FileSystemDao

## THYMELEAF

## JAVASCRIPT
