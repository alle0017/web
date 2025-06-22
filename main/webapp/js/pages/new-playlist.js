import { NewPlaylist } from "../lang/new-playlist.js";
import { error,  } from "../utils/component.js";
import { div, text, button, element, img, } from "../utils/lib.js";
import { createPlaylist, post, Api, get, listSongInPlaylist } from "../utils/router.js";
import { home } from "./home.js";
import { playlistCarousel } from "./playlist.js";
/**
 * 
 * @param {Song} song 
 */
function songCheckbox(song) {
      const input = /**@type {HTMLInputElement} */(element('input', {style: "width: 80px;"}));

      input.type = 'checkbox';
      input.name = 'songs';
      input.value = song.id + '';


      return div({
            class: "song",
            style: "padding: 20px; margin-top: 10%; width: 250px; height: 100px; max-height: 100px; max-width: 250px; justify-content: center;",
            children: [
                  img({
                        src: song.cover,
                        class: "song-cover"
                  }),
                  text(song.name),
                  input
            ]
      });
}
/**
 * Renders the playlist creation form.
 * @param {Object} params
 * @param {string} [params.error] - Optional error message to display
 * @param {Node[]} [params.songsList] - List of song nodes (checkboxes etc.)
 * @returns {HTMLElement}
 */
export const newPlaylist = (() => {
      const redirectHome = () =>  get(Api.ListPlaylist, home, () => console.error("error"));
      let redirect = redirectHome;
      const input = /**@type {HTMLInputElement} */(element('input', {id: 'text', class: 'row'}));
	const btnTxt = text(NewPlaylist.Create);
      const form = div({
            class: "card-content",
            style: "display: grid;",
            children: [
                  input,
                  button({
                        class: "bg-color row",
                        children: [btnTxt],
                        click: () => {
                              let songs = '';

                              page
                              .querySelectorAll('input[name="songs"][type="checkbox"]:checked')
                              .forEach(node => {
                                    const inp = /**@type {HTMLInputElement} */(node);

                                    songs += '&songs=' + inp.value;
                              });
                              post(
                                    createPlaylist(input.value, songs), 
						{},
                                    redirect, 
                                    () => error(NewPlaylist.Error)
                              );
                        }     
                  })
            ]
      });
      const root = div({style: "overflow-y: scroll; max-height: 400px; margin-top: 30px; justify-content: center; display: grid;"});
	const txt = text(NewPlaylist.CreateLabel);
      const page = div({
            style: "margin-top: 150px; display: flex; align-content: center; justify-content: center;",
            children: [
                  div({
                        children: [
                              div({
                                    class: "card",
                                    style: "min-width: max-content; height: 250px; padding: 20px;",
                                    children: [
                                          div({
                                                class: "card-title",
                                                children: [
                                                      txt
                                                ]
                                          }),
                                          form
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
       * @param {Playlist | null} playlist
       */
      return (songs, playlist = null) => { 

            if (playlist || songs.length <= 0) {
                  input.remove();
                  input.value = playlist.name;
            } else if (!input.isConnected) {
                  form.firstChild.before(input);
			input.value = '';
            }

		if (playlist) {
			txt.textContent = NewPlaylist.UpdateLabel;
			btnTxt.textContent = NewPlaylist.Add;
                  redirect = () => {
                        get(
                              listSongInPlaylist(playlist.id), 
                              playlistCarousel, 
                              () => error(NewPlaylist.Error),
                              playlist
                        );
                  };
		} else {
			txt.textContent = NewPlaylist.CreateLabel;
			btnTxt.textContent = NewPlaylist.Create;
                  redirect = redirectHome;
		}

            root.replaceChildren(
                  ...songs.map(song => songCheckbox(song))
            );

            return page;
      }
})()