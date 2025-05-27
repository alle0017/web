import { div, img, text } from "./lib.js"
/**
 * display a song card that 
 * can trigger action on click
 * @param {{
 *    song: Song,
 *    click?: () => void
 * }} props 
 * @fires ClickEvent
 * @example
 * ``` javascript
 * const list = [song({
      song: {
            id: 0,
            name: "first song",
            audioPath: "",
            albumName: "",
            artist: "",
            publication: "",
            cover: "./senza titolo.jpg",
            genre: ""
      },

}),song({
      song: {
            id: 0,
            name: "second song",
            audioPath: "",
            albumName: "",
            artist: "",
            publication: "",
            cover: "./senza titolo.jpg",
            genre: ""
      },

})]


document.body.append(...list);
 * ```
 */
export const song = props => {
      return div({
            class: 'card',
            click: props.click,
            children: [
                  div({
                        class: "card-title",
                        children: [text(props.song.name)],
                  }),
                  div({
                        class: "card-content",
                        children: [img({
                              src: props.song.cover,
                              class: 'song-cover'
                        })]
                  }),
            ]
      })
}

/**
 * display a song card that 
 * can trigger action on click
 * @param {{
 *    playlist: Playlist,
 *    click?: () => void
 * }} props 
 * @fires ClickEvent
 * @example
 * ``` javascript
 * const list = [song({
      song: {
            id: 0,
            name: "first song",
            audioPath: "",
            albumName: "",
            artist: "",
            publication: "",
            cover: "./senza titolo.jpg",
            genre: ""
      },

}),song({
      song: {
            id: 0,
            name: "second song",
            audioPath: "",
            albumName: "",
            artist: "",
            publication: "",
            cover: "./senza titolo.jpg",
            genre: ""
      },

})]


document.body.append(...list);
 * ```
 */
export const playlist = props => {
      return div({
            class: 'card',
            style: "padding: 10px; max-height: 150px; min-width: 200px; margin-bottom: 50px;",
            click: props.click,
            children: [
                  div({
                        class: "card-title",
                        children: [text(props.playlist.name)],
                  }),
                  div({
                        class: "card-content",
                        children: [text(`created ${props.playlist.date}`)]
                  }),
            ]
      })
}
