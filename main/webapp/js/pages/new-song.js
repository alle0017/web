import { NewSong } from "../lang/new-song.js";
import { error } from "../utils/component.js";
import { div, text, button, element, input } from "../utils/lib.js";
import { post, Api, get } from "../utils/router.js";
import { home } from "./home.js";

/**
 * The New Song Page
 * @returns {(genres: string[], errorMessage?: string) => HTMLElement}
 */
export const newSong = (() => {

	// Input fields
	const songNameInput = input({ id: 'songName', class: 'row', type: 'text'});
	songNameInput.placeholder = 'Insert song name';
	
	const artistNameInput = input({ id: 'artistName', class: 'row', type: 'text'});
	artistNameInput.placeholder = 'Insert artist name';
	
	const albumNameInput = input({ id: 'albumName', class: 'row', type: 'text'});
	albumNameInput.placeholder= 'Insert album name';
	
	const dateInput = input({ id: 'date', class: 'row', type: 'date'});
	
	const genreSelect = /**@type {HTMLSelectElement}*/(element('select', { id: 'genre', style: "width: 200px;" }));
	
	const albumImageInput = input({ id: 'albumImage', type: 'file'});
	
	const audioFileInput = input({ id: 'audioFile', type: 'file'});

	// Two columns layout (form inputs)
	const leftColumn = div({
		class: "column card-like",
		style: "height: 500px; min-width: max-content;",
		children: [
			songField("song name", songNameInput),
			songField("artist name", artistNameInput),
			songField("album name", albumNameInput),
		]
	});

	const rightColumn = div({
		class: "column card-like",
		style: "height: 500px; min-width: max-content;",
		children: [
			songField("pubblication date", dateInput),
			genreField("genre", genreSelect),
			songField("album image", albumImageInput),
			songField("audio file", audioFileInput),
		]
	});

	const formContainer = div({
		class: "two-column-container",
		style: "margin-bottom: 50px;",
		children: [leftColumn, rightColumn]
	});

	const errorDiv = div({ class: "error", style: "margin-bottom: 50px;" });

	const form = div({
		children: [
			div({ class: "card-title", style: "margin-bottom: 50px;", children: [text(NewSong.CreateLabel)] }),
			formContainer,
			errorDiv,
			button({
				class: "centered-submit-button",
				children: [text(NewSong.Create)],
				click: () => {

					// Build FormData for file upload
					const formData = new FormData();
					formData.append("songName", songNameInput.value);
					formData.append("artistName", artistNameInput.value);
					formData.append("albumName", albumNameInput.value);
					formData.append("date", dateInput.value);
					formData.append("genre", genreSelect.value);
					if (albumImageInput.files.length > 0) {
						formData.append("albumImage", albumImageInput.files[0]);
					}
					if (audioFileInput.files.length > 0) {
						formData.append("audioFile", audioFileInput.files[0]);
					}

					post(
						Api.CreateSong,
						formData,
						() => get(Api.ListPlaylist, home, () => console.error("error")),
						() => error(NewSong.Error)
					);
				}
			})
		]
	});

	const page = div({
		style: "margin-top: 150px; display: flex; align-content: center; justify-content: center;",
		children: [div({ 
			children: [div({ 
				class: "card", 
				style: "padding: 50px; width: max-content; height: max-content; margin-bottom: 100px;", 
				children: [form] 
			})] 
		})]
	});
	
	
	

	/**
	 * Renders the full page.
	 * @param {string[]} genres - list of genres to populate the select box
	 * @param {string} [errorMessage] - optional error message
	 */
	return (genres, errorMessage = null) => {

		// Populate genres
		genreSelect.replaceChildren(
			...genres.map(genre => {
				return element('option', { value: genre, children: [text(genre)] });
			})
		);

		// Handle error message
		if (errorMessage) {
			errorDiv.textContent = errorMessage;
			errorDiv.style.display = "block";
		} else {
			errorDiv.style.display = "none";
		}

		return page;
	};

	// Helpers
	function songField(label, inputElement) {
		return div({
			class: "song-creation-card",
			style: "min-width: max-content; max-height: 40px;",
			children: [
				div({ class: "card-title", children: [text(label)] }),
				div({ class: "card-content", style: "display: grid; height: 30px", children: [inputElement] })
			]
		});
	}

	function genreField(label, selectElement) {
		return div({
			class: "song-creation-card",
			style: "min-width: max-content; max-height: 40px;",
			children: [
				div({ class: "card-title", children: [text(label)] }),
				div({ class: "card-content", style: "display: grid; height: 30px", children: [selectElement] })
			]
		});
	}

})();
