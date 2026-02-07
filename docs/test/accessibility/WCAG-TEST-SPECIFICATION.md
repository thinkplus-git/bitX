# WCAG Accessibility Test Specification

## Government Enterprise Multi-Tenant Platform

**Document ID:** TEST-WCAG-001
**Version:** 1.0
**Date:** 2026-02-03
**Standard:** WCAG 2.1 Level AA

---

## 1. Overview

### 1.1 Purpose
This document defines the accessibility test cases, automation strategy, and verification procedures for ensuring WCAG 2.1 Level AA compliance across the BitX platform.

### 1.2 Scope
- All web application pages and components
- Mobile application interfaces
- Public-facing portals
- Administrative dashboards
- BitX Wiki documentation portal

---

## 2. Test Environment Setup

### 2.1 Required Tools

| Tool | Version | Purpose | License |
|------|---------|---------|---------|
| axe-core | 4.8+ | Automated WCAG testing | MPL-2.0 |
| Pa11y | 8.0+ | CLI accessibility testing | LGPL-3.0 |
| Playwright | 1.40+ | E2E test automation | Apache-2.0 |
| Lighthouse | 11.0+ | Performance & accessibility | Apache-2.0 |

### 2.2 Installation

```bash
# Install test dependencies
npm install --save-dev @axe-core/playwright axe-core pa11y lighthouse

# Install Playwright browsers
npx playwright install
```

### 2.3 Configuration

```typescript
// playwright.config.ts
import { defineConfig } from '@playwright/test';

export default defineConfig({
  testDir: './tests/accessibility',
  timeout: 30000,
  expect: {
    timeout: 5000
  },
  reporter: [
    ['html', { outputFolder: 'reports/accessibility' }],
    ['json', { outputFile: 'reports/accessibility/results.json' }]
  ],
  use: {
    baseURL: 'http://localhost:4300',
    trace: 'on-first-retry',
  },
  projects: [
    {
      name: 'chromium',
      use: { browserName: 'chromium' },
    },
    {
      name: 'firefox',
      use: { browserName: 'firefox' },
    },
    {
      name: 'webkit',
      use: { browserName: 'webkit' },
    },
  ],
});
```

---

## 3. Automated Test Cases

### 3.1 axe-core Integration

```typescript
// tests/accessibility/axe.spec.ts
import { test, expect } from '@playwright/test';
import AxeBuilder from '@axe-core/playwright';

const pages = [
  { name: 'Home', path: '/' },
  { name: 'Dashboard', path: '/dashboard' },
  { name: 'Requirements', path: '/requirements/overview' },
  { name: 'Design', path: '/design/overview' },
  { name: 'Login', path: '/auth/login' },
  { name: 'User List', path: '/users' },
  { name: 'Service Request Form', path: '/requests/new' },
];

test.describe('WCAG 2.1 AA Compliance', () => {
  for (const page of pages) {
    test(`${page.name} page should have no accessibility violations`, async ({ page: browserPage }) => {
      await browserPage.goto(page.path);

      const accessibilityScanResults = await new AxeBuilder({ page: browserPage })
        .withTags(['wcag2a', 'wcag2aa', 'wcag21a', 'wcag21aa'])
        .analyze();

      expect(accessibilityScanResults.violations).toEqual([]);
    });
  }
});

test.describe('Critical Accessibility Checks', () => {
  test('should have valid heading hierarchy', async ({ page }) => {
    await page.goto('/');

    const results = await new AxeBuilder({ page })
      .withRules(['heading-order', 'page-has-heading-one'])
      .analyze();

    expect(results.violations).toEqual([]);
  });

  test('should have sufficient color contrast', async ({ page }) => {
    await page.goto('/');

    const results = await new AxeBuilder({ page })
      .withRules(['color-contrast'])
      .analyze();

    expect(results.violations).toEqual([]);
  });

  test('should have accessible forms', async ({ page }) => {
    await page.goto('/requests/new');

    const results = await new AxeBuilder({ page })
      .withRules([
        'label',
        'form-field-multiple-labels',
        'input-button-name',
        'select-name'
      ])
      .analyze();

    expect(results.violations).toEqual([]);
  });

  test('should have accessible images', async ({ page }) => {
    await page.goto('/');

    const results = await new AxeBuilder({ page })
      .withRules(['image-alt', 'image-redundant-alt'])
      .analyze();

    expect(results.violations).toEqual([]);
  });

  test('should have accessible links', async ({ page }) => {
    await page.goto('/');

    const results = await new AxeBuilder({ page })
      .withRules(['link-name', 'link-in-text-block'])
      .analyze();

    expect(results.violations).toEqual([]);
  });
});
```

### 3.2 Keyboard Navigation Tests

```typescript
// tests/accessibility/keyboard.spec.ts
import { test, expect } from '@playwright/test';

test.describe('Keyboard Navigation', () => {
  test('should navigate through main menu with Tab key', async ({ page }) => {
    await page.goto('/');

    // Focus should start at skip link
    await page.keyboard.press('Tab');
    const skipLink = page.locator('[data-testid="skip-link"]');
    await expect(skipLink).toBeFocused();

    // Tab to logo/home
    await page.keyboard.press('Tab');
    const logo = page.locator('.logo a, .logo');
    await expect(logo).toBeFocused();

    // Continue through navigation
    const navItems = page.locator('nav a, nav button');
    const count = await navItems.count();

    for (let i = 0; i < count; i++) {
      await page.keyboard.press('Tab');
      const focusedElement = page.locator(':focus');
      await expect(focusedElement).toBeVisible();
    }
  });

  test('should trap focus in modal dialog', async ({ page }) => {
    await page.goto('/users');

    // Open modal
    await page.click('[data-testid="open-modal"]');

    // Verify modal is open
    const modal = page.locator('[role="dialog"]');
    await expect(modal).toBeVisible();

    // Tab through all focusable elements
    const focusableElements = modal.locator(
      'button, [href], input, select, textarea, [tabindex]:not([tabindex="-1"])'
    );
    const count = await focusableElements.count();

    for (let i = 0; i < count + 1; i++) {
      await page.keyboard.press('Tab');
      const focusedElement = page.locator(':focus');
      // Focus should stay within modal
      await expect(modal).toContainText(await focusedElement.textContent() || '');
    }

    // Escape should close modal
    await page.keyboard.press('Escape');
    await expect(modal).not.toBeVisible();
  });

  test('should navigate tree view with arrow keys', async ({ page }) => {
    await page.goto('/');

    // Focus tree view
    const treeView = page.locator('[role="tree"]');
    await treeView.focus();

    // Down arrow moves to next item
    await page.keyboard.press('ArrowDown');
    const firstItem = page.locator('[role="treeitem"]:first-child');
    await expect(firstItem).toBeFocused();

    // Right arrow expands item
    await page.keyboard.press('ArrowRight');
    await expect(firstItem).toHaveAttribute('aria-expanded', 'true');

    // Left arrow collapses item
    await page.keyboard.press('ArrowLeft');
    await expect(firstItem).toHaveAttribute('aria-expanded', 'false');

    // Enter selects item
    await page.keyboard.press('Enter');
    await expect(firstItem).toHaveAttribute('aria-selected', 'true');
  });

  test('should have visible focus indicators', async ({ page }) => {
    await page.goto('/');

    // Tab to first interactive element
    await page.keyboard.press('Tab');

    // Get focused element
    const focusedElement = page.locator(':focus');

    // Check focus ring is visible (outline or box-shadow)
    const outline = await focusedElement.evaluate((el) => {
      const styles = window.getComputedStyle(el);
      return {
        outline: styles.outline,
        outlineWidth: styles.outlineWidth,
        boxShadow: styles.boxShadow
      };
    });

    // Focus should be visible (outline or box-shadow present)
    const hasFocusIndicator =
      outline.outlineWidth !== '0px' ||
      outline.boxShadow !== 'none';

    expect(hasFocusIndicator).toBe(true);
  });
});
```

### 3.3 Screen Reader Compatibility Tests

```typescript
// tests/accessibility/screenreader.spec.ts
import { test, expect } from '@playwright/test';

test.describe('Screen Reader Compatibility', () => {
  test('should have proper page landmarks', async ({ page }) => {
    await page.goto('/');

    // Check for required landmarks
    await expect(page.locator('header, [role="banner"]')).toBeVisible();
    await expect(page.locator('nav, [role="navigation"]')).toBeVisible();
    await expect(page.locator('main, [role="main"]')).toBeVisible();
    await expect(page.locator('footer, [role="contentinfo"]')).toBeVisible();
  });

  test('should have descriptive page title', async ({ page }) => {
    await page.goto('/dashboard');

    const title = await page.title();
    expect(title).toContain('Dashboard');
    expect(title).toContain('BitX');
  });

  test('should have proper heading structure', async ({ page }) => {
    await page.goto('/');

    // Should have exactly one h1
    const h1Count = await page.locator('h1').count();
    expect(h1Count).toBe(1);

    // h1 should be first heading
    const firstHeading = page.locator('h1, h2, h3, h4, h5, h6').first();
    const tagName = await firstHeading.evaluate(el => el.tagName.toLowerCase());
    expect(tagName).toBe('h1');
  });

  test('should announce dynamic content changes', async ({ page }) => {
    await page.goto('/requests/new');

    // Check for aria-live regions
    const liveRegion = page.locator('[aria-live]');
    await expect(liveRegion).toBeVisible();

    // Trigger form validation
    await page.click('[type="submit"]');

    // Error messages should be in live region
    const errorMessages = page.locator('[role="alert"], [aria-live="polite"]');
    await expect(errorMessages).toContainText(/error|required|invalid/i);
  });

  test('should have accessible form labels', async ({ page }) => {
    await page.goto('/auth/login');

    // All form inputs should have associated labels
    const inputs = page.locator('input:not([type="hidden"]):not([type="submit"])');
    const count = await inputs.count();

    for (let i = 0; i < count; i++) {
      const input = inputs.nth(i);
      const id = await input.getAttribute('id');
      const ariaLabel = await input.getAttribute('aria-label');
      const ariaLabelledby = await input.getAttribute('aria-labelledby');

      // Input should have either: associated label, aria-label, or aria-labelledby
      if (id) {
        const label = page.locator(`label[for="${id}"]`);
        const hasLabel = await label.count() > 0;
        const hasAriaLabel = ariaLabel !== null;
        const hasAriaLabelledby = ariaLabelledby !== null;

        expect(hasLabel || hasAriaLabel || hasAriaLabelledby).toBe(true);
      }
    }
  });

  test('should have accessible buttons', async ({ page }) => {
    await page.goto('/');

    const buttons = page.locator('button');
    const count = await buttons.count();

    for (let i = 0; i < count; i++) {
      const button = buttons.nth(i);
      const text = await button.textContent();
      const ariaLabel = await button.getAttribute('aria-label');

      // Button should have text content or aria-label
      const hasAccessibleName = (text && text.trim().length > 0) || ariaLabel !== null;
      expect(hasAccessibleName).toBe(true);
    }
  });
});
```

### 3.4 Color Contrast Tests

```typescript
// tests/accessibility/contrast.spec.ts
import { test, expect } from '@playwright/test';
import AxeBuilder from '@axe-core/playwright';

test.describe('Color Contrast', () => {
  const testPages = ['/', '/dashboard', '/auth/login', '/requests/new'];

  for (const path of testPages) {
    test(`should meet contrast requirements on ${path}`, async ({ page }) => {
      await page.goto(path);

      const results = await new AxeBuilder({ page })
        .withRules(['color-contrast', 'color-contrast-enhanced'])
        .analyze();

      // Log any contrast issues for debugging
      if (results.violations.length > 0) {
        console.log('Contrast violations:', JSON.stringify(results.violations, null, 2));
      }

      expect(results.violations).toEqual([]);
    });
  }

  test('should have sufficient focus indicator contrast', async ({ page }) => {
    await page.goto('/');

    await page.keyboard.press('Tab');
    const focusedElement = page.locator(':focus');

    const focusStyles = await focusedElement.evaluate((el) => {
      const styles = window.getComputedStyle(el);
      return {
        outlineColor: styles.outlineColor,
        outlineWidth: styles.outlineWidth,
        boxShadow: styles.boxShadow
      };
    });

    // Focus indicator should be visible (at least 2px)
    const outlineWidthPx = parseInt(focusStyles.outlineWidth) || 0;
    expect(outlineWidthPx >= 2 || focusStyles.boxShadow !== 'none').toBe(true);
  });
});
```

### 3.5 Responsive and Zoom Tests

```typescript
// tests/accessibility/responsive.spec.ts
import { test, expect } from '@playwright/test';
import AxeBuilder from '@axe-core/playwright';

test.describe('Responsive and Zoom Accessibility', () => {
  test('should be accessible at 200% zoom', async ({ page }) => {
    await page.goto('/');

    // Set viewport to simulate 200% zoom
    await page.setViewportSize({ width: 640, height: 480 });

    // Content should not require horizontal scrolling
    const bodyWidth = await page.evaluate(() => document.body.scrollWidth);
    const viewportWidth = await page.evaluate(() => window.innerWidth);

    expect(bodyWidth).toBeLessThanOrEqual(viewportWidth + 10); // 10px tolerance

    // Run accessibility check at zoomed state
    const results = await new AxeBuilder({ page })
      .withTags(['wcag2aa'])
      .analyze();

    expect(results.violations).toEqual([]);
  });

  test('should be accessible on mobile viewport', async ({ page }) => {
    await page.setViewportSize({ width: 375, height: 667 }); // iPhone SE
    await page.goto('/');

    // Navigation should be accessible (menu button visible)
    const menuButton = page.locator('[data-testid="mobile-menu"], .menu-toggle');
    await expect(menuButton).toBeVisible();

    // Run accessibility check
    const results = await new AxeBuilder({ page })
      .withTags(['wcag2aa'])
      .analyze();

    expect(results.violations).toEqual([]);
  });

  test('should support reduced motion preference', async ({ page }) => {
    // Set reduced motion preference
    await page.emulateMedia({ reducedMotion: 'reduce' });
    await page.goto('/');

    // Animations should be disabled or reduced
    const hasAnimations = await page.evaluate(() => {
      const elements = document.querySelectorAll('*');
      for (const el of elements) {
        const styles = window.getComputedStyle(el);
        if (styles.animationDuration !== '0s' && styles.animationDuration !== '0ms') {
          return true;
        }
      }
      return false;
    });

    // With reduced motion, animations should be minimal or disabled
    // This is a soft check - logging for manual review
    if (hasAnimations) {
      console.warn('Some animations detected with reduced-motion preference');
    }
  });
});
```

---

## 4. Manual Test Checklist

### 4.1 Keyboard Testing

| Test Case | Steps | Expected Result | Pass/Fail |
|-----------|-------|-----------------|-----------|
| TAB-001 | Press Tab from page load | Skip link receives focus first | |
| TAB-002 | Tab through all interactive elements | All elements receive focus in logical order | |
| TAB-003 | Shift+Tab backwards | Focus moves in reverse order | |
| TAB-004 | Enter/Space on buttons | Buttons activate correctly | |
| TAB-005 | Arrow keys in dropdown | Options navigable with arrows | |
| TAB-006 | Escape on modal | Modal closes, focus returns | |
| TAB-007 | Tab within modal | Focus trapped within modal | |

### 4.2 Screen Reader Testing

| Test Case | Screen Reader | Steps | Expected Result | Pass/Fail |
|-----------|---------------|-------|-----------------|-----------|
| SR-001 | NVDA/VoiceOver | Navigate to page | Page title announced | |
| SR-002 | NVDA/VoiceOver | Navigate landmarks | All landmarks identified | |
| SR-003 | NVDA/VoiceOver | Read headings list | Logical heading structure | |
| SR-004 | NVDA/VoiceOver | Navigate forms | Labels read correctly | |
| SR-005 | NVDA/VoiceOver | Submit invalid form | Errors announced | |
| SR-006 | NVDA/VoiceOver | Navigate data table | Row/column headers read | |
| SR-007 | NVDA/VoiceOver | Expand tree item | State change announced | |

### 4.3 Visual Testing

| Test Case | Steps | Expected Result | Pass/Fail |
|-----------|-------|-----------------|-----------|
| VIS-001 | Zoom to 200% | No horizontal scrolling required | |
| VIS-002 | Enable high contrast mode | Content remains readable | |
| VIS-003 | Check color contrast | All text meets 4.5:1 ratio | |
| VIS-004 | Check focus visibility | Focus indicator visible (3:1 contrast) | |
| VIS-005 | Test without images | Alt text provides context | |

---

## 5. CI/CD Integration

### 5.1 GitHub Actions Workflow

```yaml
# .github/workflows/accessibility.yml
name: Accessibility Tests

on:
  push:
    branches: [main, develop]
  pull_request:
    branches: [main]

jobs:
  accessibility:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4

      - name: Setup Node.js
        uses: actions/setup-node@v4
        with:
          node-version: '20'

      - name: Install dependencies
        run: npm ci

      - name: Install Playwright browsers
        run: npx playwright install --with-deps

      - name: Build application
        run: npm run build

      - name: Start application
        run: npm run start &

      - name: Wait for application
        run: npx wait-on http://localhost:4300

      - name: Run accessibility tests
        run: npm run test:a11y

      - name: Run Lighthouse audit
        run: |
          npm install -g lighthouse
          lighthouse http://localhost:4300 \
            --output=json \
            --output-path=./reports/lighthouse.json \
            --chrome-flags="--headless --no-sandbox"

      - name: Check Lighthouse score
        run: |
          SCORE=$(cat reports/lighthouse.json | jq '.categories.accessibility.score * 100')
          echo "Accessibility score: $SCORE"
          if (( $(echo "$SCORE < 90" | bc -l) )); then
            echo "Accessibility score below 90%"
            exit 1
          fi

      - name: Upload reports
        uses: actions/upload-artifact@v4
        with:
          name: accessibility-reports
          path: reports/
```

### 5.2 Pre-commit Hook

```bash
#!/bin/bash
# .husky/pre-commit

# Run accessibility linting
npx eslint --ext .ts,.html src/ --rule 'jsx-a11y/*: error'

# Run quick accessibility check on changed files
npm run test:a11y:quick
```

---

## 6. Reporting

### 6.1 Test Report Template

```markdown
# Accessibility Test Report

**Date:** YYYY-MM-DD
**Version:** X.X.X
**Tester:** Name

## Summary

| Metric | Result |
|--------|--------|
| Total Tests | XX |
| Passed | XX |
| Failed | XX |
| Pass Rate | XX% |
| Lighthouse Score | XX/100 |

## WCAG Compliance

| Level | Status |
|-------|--------|
| Level A | ✓ Pass / ✗ Fail |
| Level AA | ✓ Pass / ✗ Fail |

## Issues Found

| ID | Severity | WCAG Criterion | Description | Component |
|----|----------|----------------|-------------|-----------|
| A11Y-001 | Critical | 1.4.3 | Low contrast text | LoginForm |

## Recommendations

1. [Issue description and fix]
2. [Issue description and fix]
```

---

## 7. Document Approval

| Role | Name | Signature | Date |
|------|------|-----------|------|
| QA Lead | | | |
| Accessibility Lead | | | |
| Development Lead | | | |

---

## 8. Revision History

| Version | Date | Author | Changes |
|---------|------|--------|---------|
| 1.0 | 2026-02-03 | Claude | Initial document creation |
