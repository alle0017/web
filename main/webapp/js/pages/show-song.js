import { div, text, img, element } from "../utils/lib.js";

/**
 * Show Song Page
 * @returns {(song: Object, genre: string, errorMessage?: string) => HTMLElement}
 */
export const displaySong = (() => {

  // Container for error messages
  const errorDiv = div({ class: "error", style: "margin: 20px 0;" });

  // Left column: cover image, song name, artist name, audio player
  const coverImg = img({ class: "song-cover-player", src: "", alt: "song cover" });
  const songNameDiv = div({ class: "card-title", style: "min-width: max-content; font-size: 24px;" });
  const artistNameDiv = div({ class: "card-title", style: "min-width: max-content; font-size: 18px;" });
  const audioElement = /** @type {HTMLAudioElement} */ (element("audio", { controls: true }));
  audioElement.textContent = "Your browser does not support the audio element.";

  const leftColumn = div({
    class: "column",
    children: [
      coverImg,
      songNameDiv,
      artistNameDiv,
      div({ children: [audioElement] })
    ]
  });

  // Right column: Album, Date, Genre info
  const albumTitle = div({ class: "card-subtitle", style: "min-width: max-content; font-size: 18px;", children: [text("Album")] });
  const albumName = div({ class: "card-text", style: "min-width: max-content; font-size: 18px;" });
  const dateTitle = div({ class: "card-subtitle", style: "min-width: max-content; font-size: 18px;", children: [text("Date")] });
  const publicationDate = div({ class: "card-text", style: "min-width: max-content; font-size: 18px;" });
  const genreTitle = div({ class: "card-subtitle", style: "min-width: max-content; font-size: 18px;", children: [text("Genre")] });
  const genreText = div({ class: "card-text", style: "min-width: max-content; font-size: 18px;" });

  const rightColumn = div({
    class: "column card-like",
    style: "height: 150px; min-width: max-content;",
    children: [
      albumTitle,
      albumName,
      dateTitle,
      publicationDate,
      genreTitle,
      genreText
    ]
  });

  // Container for two columns
  const contentContainer = div({
    class: "two-column-container",
    style: "margin-bottom: 50px;",
    children: [leftColumn, rightColumn]
  });

  // Main page container
  const pageContainer = div({
    style: "display: flex; justify-content: center; align-items: flex-start; min-height: 80vh; padding-top: 100px; width: 100%;",
    children: [contentContainer]
  });

  return (song, genre, errorMessage = null) => {
    // Populate data into elements
    coverImg.src = song.cover || "../../../../../Senza titolo.jpg";
    coverImg.alt = `Cover of ${song.name || "song"}`;

    songNameDiv.textContent = song.name || "Song Name";
    artistNameDiv.textContent = song.artist || "Artist Name";

    audioElement.src = song.audioPath || "";
    audioElement.load();

    albumName.textContent = song.albumName || "Album Name";
    publicationDate.textContent = song.publication || "Publication Date";
    genreText.textContent = genre || "Genre";

    if (errorMessage) {
      errorDiv.textContent = errorMessage;
      errorDiv.style.display = "block";
    } else {
      errorDiv.style.display = "none";
    }

    // Compose final page with possible error div below
    return div({
      children: [pageContainer, errorDiv]
    });
  };

})();
