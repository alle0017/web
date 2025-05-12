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
            click: () => {
                  console.log('clicked')
            },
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

