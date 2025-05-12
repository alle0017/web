CREATE DATABASE  IF NOT EXISTS `tiw` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `tiw`;

/*CREATE ROLE 'user'
SET DEFAULT ROLE ALL TO 'user'@'%',*/

create table `users` (
      `username` varchar(15) not null,
      `password` varchar(15) not null,
      `id` integer primary key auto_increment
) ENGINE=InnoDB AUTO_INCREMENT=111 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

create table `genre_type` (
      `id` integer primary key auto_increment,
      `name` varchar(15) not null
) ENGINE=InnoDB AUTO_INCREMENT=111 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


create table `song` (
      `id` integer primary key auto_increment,
      `name` varchar(15) not null,
      /* 
      the path to the audio file,
      a local path truncated, like "~/<file>.mp4" that should be resolved in 
      servlet as "<dir-that-is-used-as-memory>/<user-name>/<file>.mp4"
      used to break fs queries in small parts. Every user has its own dir
      */
      `audio_path` varchar(15) not null,
      `user_id` integer not null,
      `album_name` varchar(15) not null,
      `artist` varchar(15) not null,
      `publication` date not null,
      `cover` varchar(30) default 'default.png', /* not required initially*/
      /*
      could be converted in a singleton table that contains all the genres
      */
      `genre` integer not null,
      constraint `song_genre_ref`
      foreign key (`genre`) references `genre_type`(`id`),
      constraint `song_user_ref`
      foreign key (`user_id`) 
            references `users`(`id`)
            on delete cascade
            on update cascade
) ENGINE=InnoDB AUTO_INCREMENT=111 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

create table `playlist` (
      `id` integer primary key auto_increment,
      `name` varchar(15) not null,
      `user_id` integer not null,
      constraint `playlist_user_ref`
      foreign key (`user_id`) 
            references `users`(`id`)
            on delete cascade
            on update cascade
) ENGINE=InnoDB AUTO_INCREMENT=111 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

create table `playlist_song` (
      `playlist_id` integer not null,
      `song_id` integer not null,
      `ui_order` integer not null,
      primary key (`playlist_id`, `song_id`),
      constraint `playlist_ref`
      foreign key (`playlist_id`) 
            references `playlist`(`id`)
            on delete cascade
            on update cascade,
      constraint `song_ref`
      foreign key (`song_id`) 
            references `song`(`id`)
            on delete cascade
            on update cascade
) ENGINE=InnoDB AUTO_INCREMENT=111 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/**
populate the genre_type table with some default values
*/
insert into `genre_type` (name) values ('None');
insert into `genre_type` (name) values ('Pop');
insert into `genre_type` (name) values ('Rock');
insert into `genre_type` (name) values ('Jazz');
insert into `genre_type` (name) values ('Classical');
insert into `genre_type` (name) values ('Hip-Hop');
insert into `genre_type` (name) values ('R&B');
insert into `genre_type` (name) values ('Country');
insert into `genre_type` (name) values ('Reggae');
insert into `genre_type` (name) values ('Electronic');
insert into `genre_type` (name) values ('Folk');
insert into `genre_type` (name) values ('Blues');
insert into `genre_type` (name) values ('Metal');
insert into `genre_type` (name) values ('Latin');
insert into `genre_type` (name) values ('Punk');
insert into `genre_type` (name) values ('Gospel');
insert into `genre_type` (name) values ('Disco');
insert into `genre_type` (name) values ('Indie');
insert into `genre_type` (name) values ('Alternative');
insert into `genre_type` (name) values ('Soundtrack');
insert into `genre_type` (name) values ('New Age');
insert into `genre_type` (name) values ('Ska');
insert into `genre_type` (name) values ('Grunge');
insert into `genre_type` (name) values ('Funk');

/*revoke ALL on tiw.genre_type from 'user'@'%';
grant select on tiw.genre_type to 'user'@'%';*/