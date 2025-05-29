import { NewPlaylist } from "../lang/new-playlist";
import { div, text, button, element, img, span } from "../utils/lib";

/**
 * 
 * @param {Song} song 
 */
function songCheckbox(song) {
      return div({
            class: "card bg-color",
            style: "padding: 20px; margin-top: 10%; width: 100px; height: 100px; max-height: 100px; max-width: 100px; justify-content: center;",
            children: [
                  img({
                        src: song.cover,
                        class: "song-cover"
                  }),
                  text(song.name),

            ]
      });
      /*<div class="card bg-color" th:each="song: ${songs}"
            style="padding: 20px; margin-top: 10%; width: 100px; height: 100px; max-height: 100px; max-width: 100px; justify-content: center;">
            <img th:src="${song.cover}" src="../../../../../Senza titolo.jpg" class="song-cover" />
            <span th:text="${song.title}">title</span>
            <input type="checkbox" name="songs" th:value="${song.id}" style="width: 80px;" />
      </div>*/
}
/**
 * Renders the playlist creation form.
 * @param {Object} params
 * @param {string} [params.error] - Optional error message to display
 * @param {Node[]} [params.songsList] - List of song nodes (checkboxes etc.)
 * @returns {HTMLElement}
 */
export const newPlaylist = (() => {

      const input = /**@type {HTMLInputElement} */(element('input', {id: 'text', class: 'row'}));
      const root = div({style: "overflow-y: scroll; max-height: 400px; margin-top: 30px;"});
      const page = div({
            style: "margin-top: 30%; display: flex; align-content: center; justify-content: center;",
            children: [
                  div({
                        children: [
                              div({
                                    class: "card",
                                    style: "min-width: max-content;",
                                    children: [
                                    div({
                                          class: "card-title",
                                          children: [
                                                text(NewPlaylist.CreateLabel)
                                          ]
                                    }),
                                    div({
                                          class: "card-content",
                                          style: "display: grid; height: 300px",
                                          children: [
                                                input,
                                                button({
                                                      class: "bg-color row",
                                                      children: [text(NewPlaylist.Create)],
                                                      click: () => {

                                                      }
                                                })
                                          ]
                                    })
                                    ]
                              }),
                              root,
                        ]
                  })
            ]
      });

      input.type = "text";
      input.name = "playlistName";
      input.placeholder = "insert here the playlist name";


      /**
       * @param {Song[]} songs
       */
      return songs =>{ 
            return page;
      }
})()