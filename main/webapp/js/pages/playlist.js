import { div, element, img, text } from "../utils/lib.js";
import { song } from "../utils/component.js";
import { Icons, } from "../utils/router.js";
import { Playlist } from "../lang/playlist.js";


export const playlistCarousel = (() => {
      let current = 0;
      let len = 0;

      const PAGE_SIZE = 5;
      const audioLabel = text('');
      const audio = /**@type {HTMLAudioElement}*/(element("audio", {
            //@ts-ignore
            controls: true,
            innerText: Playlist.AudioNotSupported,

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
            title: Playlist.Previous,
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
                        alt: Playlist.Previous
                  })
            ]
      });
      const next = div({
            class: "button-anchor",
            title: Playlist.Next,
            style: `display: none`,

            click: () => {
                  current++;

                  if ((current + 1)*PAGE_SIZE > len) {
                        next.style.display = 'none';
                  }

                  prev.style.display = 'inline-block';
                  carousel.style.marginLeft = (-700*current) + 'px';
            },
            children: [
                  img({
                        src: Icons.Next,
                        width: 32,
                        alt: Playlist.Next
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
                                          text(Playlist.Playlist),
                                          img({ 
                                                class: 'btn',
                                                src: Icons.Modify, 
                                                width: 18
                                          })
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
                              audioPlayer
                        ]
                  })
            ]
      });


      /**
       * Renders a playlist carousel with paginated songs and audio preview.
       * @param {Song[]} songs 
       * @returns {HTMLElement}
       */
      return songs => {
            len = songs.length;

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