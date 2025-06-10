import { div, element, img, text } from "../utils/lib.js";
import { song } from "../utils/component.js";
import { get, Icons, listSongNotInPlaylist, mount, } from "../utils/router.js";
import { PlaylistLabel } from "../lang/playlist.js";
import { reorder } from "./reorder.js";
import { newPlaylist } from "./new-playlist.js";


export const playlistCarousel = (() => {
      let current = 0;
      /**
       * @type {Song[]}
       */
      let currSongs = [];
      /**
       * @type {Playlist}
       */
      let playlist;

      const PAGE_SIZE = 5;
      const audioLabel = text('');
      const audio = /**@type {HTMLAudioElement}*/(element("audio", {
            //@ts-ignore
            controls: true,
            innerText: PlaylistLabel.AudioNotSupported,

      }));
      const audioPlayer =  div({
            style: `margin-bottom: 10px; text-transform: uppercase; display: none;`,
            children: [
                  div({
                        children: [
                              audioLabel
                        ]
                  }),
                  audio
            ]
      });
      const prev = div({
            class: "button-anchor",
            title: PlaylistLabel.Previous,
            style: 'display: none',
            click: () => {
                  current--;

                  if (current <= 0) {
                        current = 0;
                        prev.style.display = 'none';
                  }

                  next.style.display = 'inline-block';
                  carousel.style.marginLeft = (-700*current) + 'px';
            },
            children: [
                  img({
                        src: Icons.Prev,
                        width: 32,
                        alt: PlaylistLabel.Previous
                  })
            ]
      });
      const next = div({
            class: "button-anchor",
            title: PlaylistLabel.Next,
            style: `display: none`,

            click: () => {
                  current++;

                  if ((current + 1)*PAGE_SIZE > currSongs.length) {
                        next.style.display = 'none';
                  }

                  prev.style.display = 'inline-block';
                  carousel.style.marginLeft = (-700*current) + 'px';
            },
            children: [
                  img({
                        src: Icons.Next,
                        width: 32,
                        alt: PlaylistLabel.Next
                  })
            ]
      });

      const carousel = div({
            style: "width: 100%; min-width: max-content;"
      });

      const page = div({
            class: "carousel",
            children: [
                  div({
                        class: "card bg-primary",
                        style: "gap: 30px;",
                        children: [
                              div({
                                    class: "card-title",
                                    style: "min-width: max-content; font-size: 24px; display: flex; gap: 20px;",
                                    children: [
                                          text(PlaylistLabel.Playlist),
                                          img({ 
                                                class: 'btn',
                                                src: Icons.Modify, 
                                                width: 18,
                                                click: () => {
                                                      mount(reorder(currSongs, playlist));
                                                }
                                          }),
                                          img({ 
                                                class: 'btn',
                                                src: Icons.Add, 
                                                width: 18,
                                                click: () => {
                                                      get(
                                                            listSongNotInPlaylist(playlist.id),
                                                            newPlaylist,
                                                            null, 
                                                            playlist
                                                      );
                                                }
                                          }),
                                    ]
                              }),
                              div({
                                    class: "card-content",
                                    style: "display: flex; gap: 10px;",
                                    children: [
                                          prev,
                                          div({
                                                style: "min-width: 700px; max-width: 700px; overflow-x: hidden;",
                                                children: [carousel]
                                          }),
                                          next
                                    ]
                              }),
                              audioPlayer,
                              
                        ]
                  })
            ]
      });


      /**
       * Renders a playlist carousel with paginated songs and audio preview.
       * @param {Song[]} songs 
       * @param {Playlist} data
       * @returns {HTMLElement}
       */
      return (songs, data) => {
            currSongs = songs;
            // ?. is conditional operator. If data is undefined it doesn't 
            // check for id, but returns undefined
            // undefined || -1 => -1 is a fallback to number type
            playlist = data;

            if (PAGE_SIZE >= songs.length) {
                  next.style.display = 'none';
            }

            carousel.replaceChildren(
                  ...songs.map(s => song({
                        style: 'width: 120px; max-width: 120px; display: inline-flex; margin-left: 20px;',
                        song: s,
                        click: () => {
                              audioLabel.textContent = s.name;
                              audio.src = s.audioPath;
                              audioPlayer.style.display = 'block';
                        }
                  }))
            );
            
            return page;
      }
})();