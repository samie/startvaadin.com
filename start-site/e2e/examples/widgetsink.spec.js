// @ts-check
const path = require('path');
const { test, expect } = require('@playwright/test');
const { openApp, finish, checkColorSchemes, checkPhone } = require('./helpers');

const REVIEW = process.env.REVIEW_SCREENSHOT_DIR || path.resolve(__dirname, '../../target/example-projects');

test('widget sink lists components, opens a sample and shows its source', async ({ page }) => {
  const errors = await openApp(page);
  await expect(page).toHaveTitle('Widget Sink');
  await expect(page.getByRole('heading', { level: 1 })).toHaveText('Widget Sink');
  await expect(page.locator('vaadin-card', { hasText: 'Tree Grid' })).toBeVisible();
  await finish(page, errors, 'widgetsink');

  await page.getByRole('tab', { name: 'List' }).click();
  await expect(page.locator('vaadin-grid')).toBeVisible();
  await page.screenshot({ path: path.join(REVIEW, 'widgetsink-list.png') });

  await page.locator('vaadin-grid').getByRole('link', { name: 'Grid', exact: true }).click();
  await expect(page.getByRole('heading', { level: 1 })).toHaveText('Grid');
  await page.screenshot({ path: path.join(REVIEW, 'widgetsink-topic.png') });
  await page.locator('vaadin-card', { hasText: 'Renderers and components' }).click();
  await expect(page.getByRole('heading', { level: 1 })).toHaveText('Grid: Renderers and components');
  await expect(page.locator('vaadin-grid vaadin-badge').first()).toBeVisible();
  await page.screenshot({ path: path.join(REVIEW, 'widgetsink-sample.png') });

  await page.getByRole('tab', { name: 'Source' }).click();
  await expect(page.locator('pre.source')).toContainText('public class GridRenderers');
  await page.screenshot({ path: path.join(REVIEW, 'widgetsink-source.png') });

  await page.getByRole('switch', { name: 'Side by side' }).click();
  await expect(page.locator('vaadin-split-layout pre.source')).toBeVisible();
  await page.screenshot({ path: path.join(REVIEW, 'widgetsink-side-by-side.png') });
  expect(errors, 'browser console errors').toEqual([]);
});

test('every sample opens without browser errors', async ({ page }) => {
  // One full page load per sample, over a hundred of them
  test.setTimeout(5 * 60_000);
  const errors = await openApp(page);
  const links = await page.locator('vaadin-side-nav-item[path^="components/"]').evaluateAll(
    (items) => items.map((item) => item.getAttribute('path')).filter((p) => p.split('/').length === 3));
  expect(links.length).toBeGreaterThan(100);
  for (const link of links) {
    await page.goto('/' + link, { waitUntil: 'networkidle' });
    await expect(page.locator('.view-header h1'), link).toBeVisible();
    expect(errors, `browser console errors on ${link}`).toEqual([]);
  }
  expect(errors, 'browser console errors').toEqual([]);
});

test('the Appearance setting switches between light, dark and the system setting', async ({ page }) => {
  const errors = await openApp(page);
  await checkColorSchemes(page, errors, 'widgetsink');
});

test('on a phone, the app reads well in light and dark', async ({ page }) => {
  await openApp(page);
  await checkPhone(page, 'widgetsink');
});

test('the drawer tree works with the arrow keys', async ({ page }) => {
  const errors = await openApp(page);
  const focused = () => page.evaluate(() => {
    const item = document.activeElement.closest('vaadin-side-nav-item');
    return item && (item.getAttribute('path') ?? item.firstChild.textContent.trim());
  });
  await page.locator('vaadin-side-nav-item[path=""]').locator('a').first().focus();
  await page.keyboard.press('ArrowDown');
  expect(await focused()).toBe('Actions');
  await page.keyboard.press('ArrowRight');
  await expect(page.locator('vaadin-side-nav-item', { hasText: 'Actions' }).first()).toHaveAttribute('expanded', '');
  await page.keyboard.press('ArrowRight');
  expect(await focused()).toBe('components/button');
  await page.keyboard.press('ArrowDown');
  expect(await focused()).toBe('components/menu-bar');
  await page.keyboard.press('ArrowLeft');
  expect(await focused()).toBe('Actions');
  await page.keyboard.press('ArrowRight');
  await page.keyboard.press('ArrowRight');
  await page.keyboard.press('Enter');
  await expect(page.getByRole('heading', { level: 1 })).toHaveText('Button');
  expect(errors, 'browser console errors').toEqual([]);
});

test('component and sample pages use the whole width of a wide screen', async ({ page }) => {
  await page.setViewportSize({ width: 2560, height: 1200 });
  const errors = await openApp(page);
  for (const url of ['/components/grid', '/components/grid/renderers']) {
    await page.goto(url, { waitUntil: 'networkidle' });
    const widths = await page.locator('.page').evaluate((view) => [view.getBoundingClientRect().width,
      ...[...view.querySelectorAll(':scope > section, :scope > .sample-layout')].map((part) => part.getBoundingClientRect().width)]);
    expect(widths[0], `${url} fills the content area`).toBeGreaterThan(2200);
    widths.slice(1).forEach((width) => expect(width, `${url} content spans the page`).toBeGreaterThan(2150));
  }
  expect(errors, 'browser console errors').toEqual([]);
});

test('side by side uses the whole width and keeps the aside its size', async ({ page }) => {
  await page.setViewportSize({ width: 1920, height: 1000 });
  const errors = await openApp(page);
  await page.goto('/components/grid/renderers', { waitUntil: 'networkidle' });
  await page.getByRole('switch', { name: 'Side by side' }).click();
  const split = await page.locator('.sample-main vaadin-split-layout').boundingBox();
  const aside = await page.locator('.sample-aside').boundingBox();
  expect(split.width, 'the example and source share most of a wide screen').toBeGreaterThan(1200);
  expect(Math.round(aside.width)).toBeLessThan(300);
  expect(aside.x, 'the aside stays beside them').toBeGreaterThan(split.x + split.width);
  await page.screenshot({ path: path.join(REVIEW, 'widgetsink-side-by-side-wide.png') });
  expect(errors, 'browser console errors').toEqual([]);
});

test('the drawer has the logo that leads home, then the search, then the menu', async ({ page }) => {
  const errors = await openApp(page);
  await page.goto('/components/grid/renderers', { waitUntil: 'networkidle' });
  const drawer = page.locator('vaadin-app-layout [slot="drawer"]');
  const logo = await drawer.getByRole('link', { name: 'Widget Sink' }).boundingBox();
  const search = await drawer.getByRole('combobox', { name: 'Search samples' }).boundingBox();
  const menu = await drawer.locator('vaadin-side-nav').boundingBox();
  expect(logo.y).toBeLessThan(search.y);
  const version = drawer.locator('.brand .version');
  await expect(version, 'the Vaadin version follows the name').toHaveText(/^\d+\.\d+\.\d+/);
  const name = await drawer.locator('.brand').getByText('Widget Sink', { exact: true }).boundingBox();
  const versionBox = await version.boundingBox();
  expect(versionBox.x).toBeGreaterThan(name.x + name.width - 1);
  expect(search.y).toBeLessThan(menu.y);

  await drawer.getByRole('combobox', { name: 'Search samples' }).fill('lazy data');
  await page.getByRole('option', { name: 'Combo Box: Lazy data' }).click();
  await expect(page.getByRole('heading', { level: 1 })).toHaveText('Combo Box: Lazy data');

  await drawer.getByRole('link', { name: 'Widget Sink' }).click();
  await expect(page.getByRole('heading', { level: 1 })).toHaveText('Widget Sink');
  await page.screenshot({ path: path.join(REVIEW, 'widgetsink-drawer.png') });
  expect(errors, 'browser console errors').toEqual([]);
});

test('the drawer toggle shows only where the drawer covers the content', async ({ page }) => {
  const errors = await openApp(page);
  await expect(page.locator('vaadin-drawer-toggle')).toBeHidden();
  await expect(page.locator('vaadin-side-nav')).toBeVisible();
  await page.setViewportSize({ width: 390, height: 844 });
  await expect(page.locator('vaadin-drawer-toggle')).toBeVisible();
  await page.locator('vaadin-drawer-toggle').click();
  await expect(page.getByRole('combobox', { name: 'Search samples' })).toBeVisible();
  expect(errors, 'browser console errors').toEqual([]);
});

test('the source is highlighted and the Copy button copies the class as shown', async ({ page, context, baseURL }) => {
  await context.grantPermissions(['clipboard-read', 'clipboard-write'], { origin: baseURL });
  const errors = await openApp(page);
  await page.goto('/components/button/variants', { waitUntil: 'networkidle' });
  await page.getByRole('tab', { name: 'Source' }).click();
  const code = page.locator('pre.source');
  await expect(code.locator('.tok-keyword').first()).toHaveText('public');
  await expect(code).not.toContainText('@Sample');
  await page.getByRole('button', { name: 'Copy' }).click();
  await expect(page.getByRole('button', { name: 'Copied' })).toBeVisible();
  const copied = await page.evaluate(() => navigator.clipboard.readText());
  expect(copied.startsWith('public class ButtonVariants extends Composite<Div>')).toBe(true);
  await page.screenshot({ path: path.join(REVIEW, 'widgetsink-source.png') });
  expect(errors, 'browser console errors').toEqual([]);
});

test('search finds a sample by Java class name, and its page names the class and tag', async ({ page }) => {
  const errors = await openApp(page);
  await page.getByRole('combobox', { name: 'Search samples' }).fill('IntegerRangeSlider');
  await page.getByRole('option', { name: 'Slider: Range' }).click();
  await expect(page.getByRole('heading', { level: 1 })).toHaveText('Slider: Range');
  const facts = page.locator('.facts');
  await expect(facts).toContainText('com.vaadin.flow.component.slider.IntegerSlider');
  await expect(facts).toContainText('<vaadin-slider>');
  await expect(facts).toContainText('Since 25.1');
  expect(errors, 'browser console errors').toEqual([]);
});
