const { chromium } = require('playwright');

(async () => {
  const browser = await chromium.launch({ headless: true });
  const page = await browser.newPage();

  console.log('Navigating to http://localhost:4200...');
  await page.goto('http://localhost:4200', { waitUntil: 'networkidle' });

  // Wait for Angular to render
  await page.waitForTimeout(3000);

  // Take screenshot
  await page.screenshot({ path: '/tmp/wiki-screenshot.png', fullPage: true });
  console.log('Screenshot saved to /tmp/wiki-screenshot.png');

  // Check page content
  const bodyText = await page.textContent('body');
  console.log('\n--- Page Content Preview ---');
  console.log(bodyText.substring(0, 1000));

  // Check for dashboard elements
  const hasDashboard = await page.locator('app-dashboard').count();
  const hasStatsCard = await page.locator('app-stats-card').count();
  const hasDataGrid = await page.locator('app-data-grid').count();
  const hasDonutChart = await page.locator('app-donut-chart').count();

  console.log('\n--- Component Check ---');
  console.log(`app-dashboard: ${hasDashboard}`);
  console.log(`app-stats-card: ${hasStatsCard}`);
  console.log(`app-data-grid: ${hasDataGrid}`);
  console.log(`app-donut-chart: ${hasDonutChart}`);

  // Check for debug message
  const html = await page.content();
  if (html.includes('currentPagePath')) {
    const match = html.match(/currentPagePath = (\w+)/);
    console.log(`\nDebug: currentPagePath = ${match ? match[1] : 'not found'}`);
  }

  await browser.close();
  console.log('\nTest complete!');
})();
