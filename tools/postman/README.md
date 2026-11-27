# Postman + Newman

Import `shopsphere-api-practice.postman_collection.json` into Postman. Send the GET request and review the Tests tab.

Newman CLI (Node.js required):
```powershell
npm install -g newman
newman run tools/postman/shopsphere-api-practice.postman_collection.json
```

ReqRes is a public demo service; it may change, rate-limit or require an API key. Replace `baseUrl` and request details with your approved API environment for real project practice.
