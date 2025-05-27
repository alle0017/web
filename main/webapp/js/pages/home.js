import { div, img, text } from "../utils/lib.js";
import { playlist } from "../utils/component.js";
import { baseUrl, get } from "../utils/router.js";

/**
 * @param {Playlist[]} playlists 
 */
export default function home(playlists) {
      let content;

      if (!playlists || playlists.length < 1) {
            content = div({
                  children: [
                        text("no playlist created!")
                  ]
            });
      } else {
            content = div({
                  style: "display: flex; padding: 50px; justify-content: center; width: 100%; height: 350px; overflow-y: scroll;",
                  children: playlists
                  .map(p => 
                        playlist({
                              playlist: p, 
                              click: () => {
                                    get(`${baseUrl}/app/list-playlist-song?playlistId=${p.id},index=0}`, () => null);
                              }
                        })
                  )
            });
      }

      return div({
            children: [
                  div({
                        class: 'title',
                        children: [
                              img({
                                    src: `${baseUrl}/resources/icons/playlist.svg`,
                                    width: 32
                              }),
                              text('Explore your playlists')
                        ]
                  }),
                  content
            ]
      });
}