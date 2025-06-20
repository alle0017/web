import { home } from "./pages/home.js";
import { newPlaylist } from "./pages/new-playlist.js";
import { newSong } from "./pages/new-song.js"
import { Api, get, } from "./utils/router.js";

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

		get(Api.AllSongs, newPlaylist, () => console.error("error"));
	});
	document.getElementById('new-song').addEventListener('click', e => {
		if (active && active === e.target)
			if (active) {
				active.classList.remove('active');
			}

		active = /**@type {HTMLElement}*/(e.target);
		active.classList.add('active');

		// load genres & call 
		get(Api.GetGenres, newSong, () => console.error("error"));

	});

	get(Api.ListPlaylist, home, () => console.error("error"));
});