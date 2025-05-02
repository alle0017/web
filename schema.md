## login

### servlet

```java
class UserServlet {
      login(){
            doPost()
      }
      logout(){
            doPost()
      }
      register(){
            doPost()
      }
}
```
### service
```java
class UserService {
     checkExist( username ){

     }

     registerUser( username, password ){

     }
     
     isPasswordCorrect( passwordSent, actualPassword ){

     }

     getUserData( username ){

     }
}
```

### dao

```java
class UserDao {
      get( username ){

      }
      
      create( username, password ){

      }
}
```

## songs

### servlet

```java
class SongsServlet {
      // no user id because saved in session
      create( name, audioBlob, albumName, artist, publication, cover, genre ){
            // controls
            try{
                  var path = audioDao.create( name, session.get("username"), audioBlob ); 
                  songService.create(name,path,albumName,artist,publication,cover,genre);
            }catch(e){

            }
      }

      getSongInfo( songId ){

      }    

      getSongAudio( songName ){

      }

      getSongList(){

      }

}
```

### service

```java
class SongsService {
      
      create(userId,name,path,albumName,artist,publication,cover,genre){

      }

      getInfo( songId ){
            
      }

      getSongListForUser( userId ){

      }

}
```

### dao

```java
class SongsDao {
      getInfo( songId ){

      }

      getSongList( userId ){

      }
      
      create(userId,name,path,albumName,artist,publication,cover,genre) {

      }
}
```

```java
class FSDao {
     // no user id because saved in session
      Audio getAudio( username, audioPath ){

      }

      AudioPath storeAudio( username, songName, audio ){

      }

      getAudioPath( username, audioPath ){

      }

      storeImage(){

      }

      getImagePath(){
            
      }
}
```

## playlist

### servlet

```java
class PlaylistServlet {
      create( name, List<int> songs ){

      }

      list(){

      }

      get( playlistId ){

      }

      reorder( playlistId, Map<songId,uiOrder> songs ){
            
      }
}
```
### service
```java
class PlaylistService {
      create( userId, name, List<int> songs ){

      }

      list( userId ){

      }

      get( playlistId ){

      }

      reorder( playlistId, Map<songId,uiOrder> songs ){
            
      }
}
```

### dao

```java
class PlaylistDao {
      createPlaylist( userId, name ){

      }

      addSongToPlaylist( playlistId, songId, uiOrder ){

      }

      listAllPlaylists( userId ){

      }

      getSongForPlaylist( playlistId ){

      }

      changeUiOrder( playlistId, songId, uiOrder ){

      }
}
```