/*
select all songs in a playlist,
with their name,audio and cover
ordered by the ui_order
*/
select s.name,s.audio_path,s.cover
from song as s join playlist_song as ps on s.id = ps.song_id
where ? = ps.playlist_id
order by ps.ui_order asc

/**
select all playlists of a user
*/
select p.name,p.id
from playlist as p
where p.user_id = ?;

/**
select all songs of a user, 
ordered by artist and publication date,
ascendant
*/
select s.id, s.name, s.album_name, s.artist, s.publication, s.cover, g.genre
from song as s join genre_type as g on s.genre = g.id
where s.user_id = ?;
order by s.artist asc, s.publication asc;

insert into users (username,password) values (?,?);

insert into playlist_song (song_id,playlist_id,ui_order) 
select ?,playlist_id,? 
from playlist as p
where ? = name

UPDATE playlist_song ps
JOIN playlist p ON ps.playlist_id = p.id
SET ps.ui_order = ?
WHERE ps.song_id = ? AND ps.playlist_id = ? AND p.user_id = ?;

update playlist_song
set ui_order = ?
where song_id = ? and playlist_id = ?

select user_id
from playlist
where id = ?;


