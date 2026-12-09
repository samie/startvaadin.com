// Copies the code shown next to a "Copy" button (class copy-source) to the clipboard.
// The browser only allows this in the click itself, so it can't wait for the server.
// A static file, so loading it needs no frontend build.
document.addEventListener('click', (event) => {
  const button = event.composedPath().find((node) => node.classList && node.classList.contains('copy-source'));
  const code = button && button.closest('.source-view').querySelector('pre.source');
  if (code && navigator.clipboard) {
    navigator.clipboard.writeText(code.textContent);
  }
});
