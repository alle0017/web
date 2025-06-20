/**
 * set of helper functions that 
 * are useful for making requests and 
 * implement basic routing inside the spa
 */

function getBaseUrl() {
  const path = window.location.pathname.split('/');
  if (path.length > 1 && path[1] !== '') {
    return 'http://localhost:8080/' + path[1];
  }
  return window.location.origin;
}

export const baseUrl = getBaseUrl();

/**
 * enum that collects all API/url related to the app
 * @see {Icons} for more detailed url to icons
 * @readonly
 * @enum {Readonly<string>}
 */
export const Api = {
      ListPlaylist: `${baseUrl}/app/list-playlist`,
      ListSongsInPlaylist: `${baseUrl}/app/list-playlist-song`,
      Reorder: `${baseUrl}/app/reorder`,
      CreatePlaylist: `${baseUrl}/app/create-playlist`,
      AvailableSongs: `${baseUrl}/app/list-available-song`,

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
      Save: `${Api.Icon}/save.svg`,
      Add: `${Api.Icon}/add.svg`,
}
/**
 * 
 * @param {number} playlistId 
 * @returns 
 */
export const listSongInPlaylist = playlistId => Api.ListSongsInPlaylist + `?playlistId=${playlistId}`;
/**
 * 
 * @param {number} playlistId 
 * @returns 
 */
export const listSongNotInPlaylist = playlistId => Api.AvailableSongs + `?playlistId=${playlistId}`;
/**
 * 
 * @param {string} playlist name of the playlist
 * @param {string} songs song inserted into the playlist
 * @returns 
 */
export const createPlaylist = (playlist, songs) =>{
      const res = Api.CreatePlaylist + `?playlistName=${playlist.replace(' ', '%20')}&${songs}`;
      console.log(res);
      return res;
};

/**
 * 
 * @param {number} playlistId 
 * @returns 
 */
export const reorderUrl = playlistId => Api.Reorder + `?playlistId=${playlistId}`;
/**
 * attaches an element as page. used for non-navigation triggered transitions
 * @param {HTMLElement} page 
 */
export const mount = page => {
      const root = document.getElementById('root');

      root.childNodes.forEach(child => child.remove());
      root.appendChild(page);
}
/**
 * 
 * @param {string} url url to query to get next page info
 * @param {(data: {}, extra: {}) => HTMLElement} callback - function that converts 
 * XMLHTTPRequest result into a DOM node, that will be used as next page. Extra parameter 
 * is any message that should be passed across pages without requesting it
 * @param {() => void} [error=null] - function that is used in case of error
 */
export function get(url, callback, error = null, extra = null) {
      const req = new XMLHttpRequest();

      req.open('GET', url, true);
      req.setRequestHeader("Content-Type", "application/json");
      req.send();

      req.onload = () => {
			console.log("Raw response from server:", req.responseText);
            if (req.status >= 200 && req.status < 300) {
                  try {
                        const data = JSON.parse(req.responseText);
                        const page = callback(data, extra);
                        mount(page);
                  } catch (e){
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

/**
 * 
 * @param {string} url url where to POST something
 * @param {unknown} data data to post
 * @param {() => void} callback - function that performs a side effect after the post return a successful status
 * @param {() => void} [error=null] - function that is used in case of error
 */
export function post(url, data, callback, error = null) {
      const req = new XMLHttpRequest();

      req.open('POST', url, true);
      req.send(JSON.stringify(data));

      req.onload = () => {
			console.log("Raw response from server:", req.responseText);
            if (req.status >= 200 && req.status < 300) {
                  try {
                        callback();
                  } catch (e){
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