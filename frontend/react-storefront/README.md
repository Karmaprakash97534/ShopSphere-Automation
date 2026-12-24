# ShopSphere React Storefront

A responsive React + Vite storefront UI built as a portfolio companion to the ShopSphere QA automation framework.

## Features
- Responsive desktop and mobile layout
- Product search and category filters
- Add-to-bag interaction with quantity and subtotal
- Accessible labels and live cart feedback
- INR price formatting
- No backend, authentication, payment, or order API is connected

## Run locally
Requires Node.js 18+.

```bash
npm install
npm run dev
```

Create a production bundle:

```bash
npm run build
npm run preview
```

## QA ideas
- Search returns matching products and empty state
- Category filters show only matching products
- Adding the same product increments quantity
- Subtotal equals price multiplied by quantity
- Cart count matches total quantities
- Responsive layout at mobile and desktop viewports

The UI uses sample data and illustrative product icons. It is a learning/portfolio demo, not a production commerce service.