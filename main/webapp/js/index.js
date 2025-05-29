import { home } from "./pages/home.js";
import { newPlaylist } from "./pages/new-playlist.js";
import { Api, get, mount } from "./utils/router.js";

window.addEventListener('load', () => {
      /**
       * @type {HTMLElement}
       */
      let active;

      document.getElementById('home').addEventListener('click', e => {
            if (active && active === e.target)
                  return;

            if (active) {
                  active.classList.remove('active');
            }

            active = /**@type {HTMLElement}*/(e.target);
            active.classList.add('active');

            get(Api.ListPlaylist, home, () => console.error("error"));
      });
      document.getElementById('create').addEventListener('click', e => {
            if (active && active === e.target)
                  return;

            if (active) {
                  active.classList.remove('active');
            }

            active = /**@type {HTMLElement}*/(e.target);
            active.classList.add('active');

            //get(Api.ListPlaylist, home, () => console.error("error"));
            mount(      
                  newPlaylist([
                        
                  ])
            );
      });
      document.getElementById('new-song')

      get(Api.ListPlaylist, home, () => console.error("error"));
});