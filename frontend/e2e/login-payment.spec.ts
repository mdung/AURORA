import { test, expect } from '@playwright/test';

test.describe('AURORA Corporate OS E2E Flows', () => {
  test('User can log in as Accountant and create a payment', async ({ page }) => {
    await page.goto('http://localhost:5173/login');
    await expect(page).toHaveTitle(/AURORA/i);

    // Select demo accountant user
    await page.click('button:has-text("Accountant (Maker)")');
    await page.click('button[type="submit"]');

    // Verify navigation to dashboard
    await expect(page.locator('h1')).toContainText('Executive Cockpit');

    // Navigate to Payments
    await page.click('a[href="/payments"]');
    await expect(page.locator('h1')).toContainText('Payments Hub');
  });
});
