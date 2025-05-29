import { div, element, img, text } from "../utils/lib.js";
import { song } from "../utils/component.js";
import { baseUrl } from "../utils/router.js";

/**
 * Renders a playlist carousel with paginated songs and audio preview.
 * @param {Song[]} songs 
 * @param {Object} [options]
 * @param {number} [options.index=0] - Current page index
 * @param {number} [options.current=0] - Index of the current song to preview
 * @returns {HTMLElement}
 */
export default function playlistCarousel(songs) {
      let current = 0;
      const PAGE_SIZE = 5;
      const audioLabel = text('');
      const audio = /**@type {HTMLAudioElement}*/(element("audio", {
            //@ts-ignore
            controls: true,
            innerText: "Your browser does not support the audio element.",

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
            title: "previous group",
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
                        src: `${baseUrl}/resources/icons/previous.svg`,
                        width: 32,
                        alt: "previous"
                  })
            ]
      });
      const next = div({
            class: "button-anchor",
            title: "next group",
            style: `display: ${PAGE_SIZE < songs.length? 'inline-block' : 'none'}`,

            click: () => {
                  current++;

                  if ((current + 1)*PAGE_SIZE > songs.length) {
                        next.style.display = 'none';
                  }

                  prev.style.display = 'inline-block';
                  carousel.style.marginLeft = (-700*current) + 'px';
            },
            children: [
                  img({
                        src: `${baseUrl}/resources/icons/next.svg`,
                        width: 32,
                        alt: "next"
                  })
            ]
      });

      const carousel = div({
            style: "width: 100%; min-width: max-content;",
            children: songs.map(s => song({
                  style: 'width: 120px; max-width: 120px; display: inline-flex; margin-left: 20px;',
                  song: s,
                  click: () => {
                        audioLabel.textContent = s.name;
                        audio.src = s.audioPath;
                        audioPlayer.style.display = 'block';
                  }
            }))
      });

      return div({
            class: "carousel",
            children: [
                  div({
                        class: "card bg-primary",
                        style: "gap: 30px;",
                        children: [
                              div({
                                    class: "card-title",
                                    style: "min-width: max-content; font-size: 24px;",
                                    children: [text("Playlist")]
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
}