// Arrow keys for the drawer's Side Nav, so it works like a tree from the keyboard:
// Up and Down move between the visible items, Right opens an item or moves into it,
// Left closes it or moves to its parent, Home and End go to the first and last item.
// Enter and Space keep their own meaning (follow the link, toggle the item).
// A static file, so loading it needs no frontend build.
document.addEventListener('keydown', (event) => {
  const item = event.composedPath().find((node) => node.localName === 'vaadin-side-nav-item');
  const nav = item && item.closest('vaadin-side-nav');
  if (!nav || event.altKey || event.ctrlKey || event.metaKey || event.shiftKey) {
    return;
  }
  const children = (parent) => [...parent.children].filter((child) => child.localName === 'vaadin-side-nav-item');
  const visible = (parent) => children(parent)
    .flatMap((child) => [child, ...(child.expanded ? visible(child) : [])]);
  const items = visible(nav);
  const index = items.indexOf(item);
  let target;
  switch (event.key) {
    case 'ArrowDown':
      target = items[index + 1];
      break;
    case 'ArrowUp':
      target = items[index - 1];
      break;
    case 'Home':
      target = items[0];
      break;
    case 'End':
      target = items[items.length - 1];
      break;
    case 'ArrowRight':
      if (children(item).length && !item.expanded) {
        item.expanded = true;
        target = item;
      } else {
        target = children(item)[0];
      }
      break;
    case 'ArrowLeft':
      if (item.expanded) {
        item.expanded = false;
        target = item;
      } else {
        target = item.parentElement.closest('vaadin-side-nav-item');
      }
      break;
    default:
      return;
  }
  event.preventDefault();
  if (target) {
    // An item with a link takes focus on its link, a label-only item on its toggle button
    const part = target.path != null ? '#link' : '[part="toggle-button"]';
    target.shadowRoot.querySelector(part).focus();
  }
});
