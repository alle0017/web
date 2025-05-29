import { div, img, text } from "../utils/lib.js";
import { error, playlist } from "../utils/component.js";
import { get, Icons, listSongInPlaylist } from "../utils/router.js";
import { playlistCarousel } from "./playlist.js";
import { Home } from "../lang/home.js";


export const home = (() => {
      const root = div({
            style: `
                  padding: 50px; 
                  padding-top: 100px;
                  width: 100%; 
                  height: 350px; 
                  overflow-y: scroll; 
                  flex-direction: column; 
                  display: flex; 
                  align-items: center; 
                  gap: 20px;`,
      });
      const page =  div({
            children: [
                  div({
                        class: 'title',
                        children: [
                              img({
                                    src: Icons.Playlist,
                                    width: 32
                              }),
                              text(Home.Explore),
                        ]
                  }),
                  root
            ]
      });
      const noContent = div({
                        style: 'display: flex; justify-content: center; align-content: center; padding: 50px;',
                        children: [
                              text(Home.NoPlaylist)
                        ]
                  });

      /**
       * @param {Playlist[]} playlists 
       */
      return playlists => {

            if (!playlists || playlists.length < 1) {
                  root.replaceChildren(noContent);
            } else {
                  root.replaceChildren(
                        ...playlists
                        .map(p => 
                              playlist({
                                    playlist: p, 
                                    click: () => {
                                          get(
                                                listSongInPlaylist(p.id), 
                                                playlistCarousel, 
                                                () => error(Home.Error),
                                                { id: p.id }
                                          );
                                    }
                              })
                        )
                  );
            }
            return page;
      }
})()