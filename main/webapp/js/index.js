import home from "./pages/home.js";
import { baseUrl, get } from "./utils/router.js";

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

            get(`${baseUrl}/app/list-playlist`, home, () => console.error("error"));
      });
      document.getElementById('create')
      document.getElementById('new-song')

      get(`${baseUrl}/app/list-playlist`, home, () => console.error("error"));
});