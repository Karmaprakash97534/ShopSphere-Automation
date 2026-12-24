# ShopSphere Frontend Playwright Tests

End-to-end smoke/regression coverage for both portfolio storefront demos.

## Run locally
Requires Node.js 20+.

```bash
cd frontend/react-storefront && npm install
cd ../angular-storefront && npm install
cd ../e2e && npm install
npx playwright install chromium
npm test
```

The Playwright config starts both dev servers automatically:
- React: http://127.0.0.1:5173
- Angular: http://127.0.0.1:4200

## Coverage
- Storefront heading and initial rendering
- Category filtering
- Product search and empty state
- Add-to-bag interaction and price display
- Mobile viewport smoke check

These tests validate the sample-data frontend demos only. They do not test a production backend, login, payment, or order processing.