import { expect, test } from '@playwright/test';

test('renders storefront and filters products by category', async ({ page }) => {
  await page.goto('/');
  await expect(page.getByRole('heading', { name: /good things/i })).toBeVisible();
  await page.getByRole('button', { name: 'Tech', exact: true }).click();
  await expect(page.getByRole('heading', { name: 'Studio Headphones' })).toBeVisible();
  await expect(page.getByRole('heading', { name: 'Everyday Backpack' })).toHaveCount(0);
});

test('search shows matching products and an empty state', async ({ page }) => {
  await page.goto('/');
  await page.getByRole('textbox', { name: 'Search products' }).fill('coffee');
  await expect(page.getByRole('heading', { name: 'Ceramic Coffee Set' })).toBeVisible();
  await page.getByRole('textbox', { name: 'Search products' }).fill('not-a-real-product');
  await expect(page.getByText(/no matches yet/i)).toBeVisible();
});

test('adds products to bag and updates quantity and subtotal', async ({ page }) => {
  await page.goto('/');
  await page.getByRole('button', { name: /add to bag/i }).first().click();
  await page.getByRole('button', { name: /add to bag/i }).first().click();
  await expect(page.getByRole('link', { name: /shopping bag with 2 items/i })).toBeVisible();
  await expect(page.getByText('Studio Headphones × 2')).toBeVisible();
  await expect(page.locator('.bag-total strong')).toHaveText('₹4,998');
});

test('keeps product cards usable on a mobile viewport', async ({ page }) => {
  await page.setViewportSize({ width: 375, height: 812 });
  await page.goto('/');
  await expect(page.getByRole('heading', { name: 'Find your favourite.' })).toBeVisible();
  await expect(page.getByRole('button', { name: /add to bag/i }).first()).toBeVisible();
});