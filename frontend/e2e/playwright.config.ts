import { defineConfig, devices } from '@playwright/test';

export default defineConfig({
  testDir: './tests',
  fullyParallel: true,
  forbidOnly: Boolean(process.env.CI),
  retries: process.env.CI ? 1 : 0,
  reporter: [['list'], ['html', { open: 'never' }]],
  use: {
    trace: 'retain-on-failure',
    screenshot: 'only-on-failure'
  },
  projects: [
    {
      name: 'react-chromium',
      testMatch: 'react.spec.ts',
      use: { ...devices['Desktop Chrome'], baseURL: 'http://127.0.0.1:5173' }
    },
    {
      name: 'angular-chromium',
      testMatch: 'angular.spec.ts',
      use: { ...devices['Desktop Chrome'], baseURL: 'http://127.0.0.1:4200' }
    }
  ],
  webServer: [
    {
      command: 'npm run dev -- --host 127.0.0.1',
      cwd: '../react-storefront',
      url: 'http://127.0.0.1:5173',
      reuseExistingServer: !process.env.CI,
      timeout: 120_000
    },
    {
      command: 'npm start -- --host 127.0.0.1',
      cwd: '../angular-storefront',
      url: 'http://127.0.0.1:4200',
      reuseExistingServer: !process.env.CI,
      timeout: 120_000
    }
  ]
});