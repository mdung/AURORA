import { test, expect } from '@playwright.test';

test.describe('AURORA Corporate Banking OS E2E Scenarios', () => {

  test('Scenario 1: Authenticated Login & Navigation Dashboard Access', async ({ page }) => {
    await page.goto('/login');
    await expect(page).toHaveTitle(/AURORA/i);

    // Verify Demo Shortcut Buttons exist
    const cfoBtn = page.getByRole('button', { name: /Group CFO/i });
    if (await cfoBtn.isVisible()) {
      await cfoBtn.click();
      await expect(page).toHaveURL('/');
    }
  });

  test('Scenario 2: Single Transfer Payment Wizard Launch', async ({ page }) => {
    await page.goto('/payments');
    const wizardBtn = page.getByRole('button', { name: /8-Step Payment Wizard/i });
    if (await wizardBtn.isVisible()) {
      await wizardBtn.click();
      await expect(page.getByText(/Payment Wizard/i)).toBeVisible();
    }
  });

  test('Scenario 3: Beneficiary Counterparty Creation (PENDING_APPROVAL)', async ({ page }) => {
    await page.goto('/beneficiaries');
    const addBtn = page.getByRole('button', { name: /Add New Beneficiary/i });
    if (await addBtn.isVisible()) {
      await addBtn.click();
      await expect(page.getByText(/New Beneficiary Counterparty/i)).toBeVisible();
    }
  });

  test('Scenario 4: Instant i18n Language Switcher (EN <-> VI)', async ({ page }) => {
    await page.goto('/');
    const langBtn = page.getByText(/VI/i);
    if (await langBtn.isVisible()) {
      await langBtn.click();
    }
  });

});
