import { div, img, text } from "./lib.js"
/**
 * display a song card that 
 * can trigger action on click
 * @param {{
 *    song: Song,
 *    click?: () => void,
 *    style?: string,
 *    drag?: (e: DragEvent) => void,
 *    drop?: (e: DragEvent) => void,
 *    dragover?: (e: DragEvent) => void,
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
            style: props.style,
            dragstart: props.drag,
            dragover: props.dragover,
            drop: props.drop,
            draggable: props.drag? 'true': 'false',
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
 *    click?: () => void,
 * }} props 
 * @fires ClickEvent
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


/**
 * display an error message
 * @param {string} message 
 */
export const error = message => {
      const toast = div({
            style: `
                  width: 300px; 
                  height: 100px; 
                  border-radius: 5px; 
                  text-align: center; 
                  color:rgb(255, 255, 255); 
                  background-color: #e57070; 
                  font-size: 18px; 
                  padding: 10px; 
                  text-transform: uppercase; 
                  position: fixed; 
                  top: 20px; 
                  right: 10px;`,
            children: [
                  text(message)
            ]
      })
      document.body.appendChild(toast);

      setTimeout(() => toast.remove(), 5000);
}