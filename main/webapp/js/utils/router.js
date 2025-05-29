/**
 * set of helper functions that 
 * are useful for making requests and 
 * implement basic routing inside the spa
 */

export const baseUrl = 'http://localhost:8080/webapp';

/**
 * enum that collects all API/url related to the app
 * @see {Icons} for more detailed url to icons
 * @readonly
 * @enum {Readonly<string>}
 */
export const Api = {
      ListPlaylist: `${baseUrl}/app/list-playlist`,
      ListSongsInPlaylist: `${baseUrl}/app/list-playlist-song`,
      Icon: `${baseUrl}/resources/icons`,
}
/**
 * enum of all icons available 
 * @readonly
 * @enum {Readonly<string>}
 */
export const Icons = {
      Modify: `${Api.Icon}/modify.svg`,
      Next: `${Api.Icon}/next.svg`,
      Prev: `${Api.Icon}/previous.svg`,
      Playlist: `${Api.Icon}/playlist.svg`,

}
/**
 * 
 * @param {number} playlistId 
 * @returns 
 */
export const listSongInPlaylist = playlistId => Api.ListSongsInPlaylist + `?playlistId=${playlistId}`;

/**
 * 
 * @param {string} url url to query to get next page info
 * @param {(data: {}) => HTMLElement} callback - function that converts 
 * XMLHTTPRequest result into a DOM node, that will be used as next page
 * @param {() => void} [error=null] - function that is used in case of error
 */
export function get(url, callback, error = null) {
      const req = new XMLHttpRequest();

      req.open('GET', url, true);
      req.setRequestHeader("Content-Type", "application/json");
      req.send();

      req.onload = () => {
            if (req.status >= 200 && req.status < 300) {
                  try {
                        const data = JSON.parse(req.responseText);
                        const page = callback(data);
                        const root = document.getElementById('root');

                        root.childNodes.forEach(child => child.remove());
                        root.appendChild(page);
                  } catch {
                        if (error) {
                              error();
                        }
                  }
                  
            } else if (error) {
                  error();
            }
      }

      if (error) {
            req.onerror = error;
      }

}