import { Reorder } from "../lang/reorder.js";
import { error, song } from "../utils/component.js";
import { div, button, text, img } from "../utils/lib.js"
import { Icons, mount, post, reorderUrl } from "../utils/router.js";
import { playlistCarousel } from "./playlist.js";

export const reorder = (() => {
      /**
       * @type {Playlist}
       */
      let playlist;
      /**
       * @type {Map<HTMLElement,Song>}
       */
      const map = new Map();

      const root = div({
            style: `
                  padding: 50px; 
                  padding-top: 100px;
                  width: 100%; 
                  flex-direction: column; 
                  display: flex; 
                  align-items: center; 
                  gap: 20px;`,
      });
      const page = div({
            style: `
                  width: 100%; 
                  flex-direction: column; 
                  display: flex; 
                  align-items: center;`,
            children: [
                  root,
                  button({
                        style: `display: flex; gap: 20px;`,
                        click: () => {
                              const res = [];

                              root.childNodes.forEach( child => {
                                    const node = /**@type {HTMLElement}*/(child);

                                    if (!map.has(node)) {
                                          return;
                                    }           

                                    res.push(map.get(node));
                              });

                              post(reorderUrl(playlist.id), res.map(song => song.id), () => {
                                    mount(playlistCarousel(res, playlist));
                              }, () => error(Reorder.Error))
                        },
                        children: [
                              img({ 
                                    src: Icons.Save, 
                                    width: 18,
                              }),
                              text(Reorder.Save)
                        ]
                  })
            ]
      });

      /**
       * @param {Song[]} songs
       * @param {Playlist} data
       */
      return (songs, data) => {
            playlist = data;
            map.clear();
            /**
             * @type {HTMLElement}
             */
            let current;

            root.replaceChildren(
                  ...songs.map(s => {
                        const self = song({
                              song: s,
                              style: 'width: 250px;',
                              drag: () => {
                                    current = self;
                              },
                              dragover: e =>  {
                                    e.preventDefault();
                                    e.dataTransfer.dropEffect = "move";
                              },
                              drop: e => {
                                    e.preventDefault();
                                    if (current === self) {
                                          return;
                                    }
                                    current.remove();
                                    self.before(current);
                              }
                        });

                        map.set(self,s);
                        return self;
                  })
            );
            return page;
      }
})()