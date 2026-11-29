# Angular E-Commerce Frontend

## Folder structure

```text
frontend/
├── angular.json
├── package.json
├── proxy.conf.json
├── tsconfig.json
├── tsconfig.app.json
└── src/
    ├── index.html
    ├── main.ts
    ├── styles.css
    ├── assets/
    └── app/
        ├── app.component.*
        ├── app.config.ts
        ├── app.routes.ts
        ├── core/services/api.service.ts
        ├── shared/models/
        └── features/
            ├── auth/
            ├── cart/
            └── products/
```

## Installation and run steps

1. Install Node.js 20 or newer with npm.
2. Open PowerShell and enter:

```powershell
node --version
npm --version
```

3. Install Angular CLI:

```powershell
npm install -g @angular/cli@20
```

4. Start Eureka Server first, then the auth, user, product, cart, order, and gateway services. The gateway must run on port `8080`.
5. Open the frontend folder:

```powershell
cd C:\Users\ASUS\Downloads\Full-Stack-E-Commerce\frontend
npm install
npm start
```

6. Open `http://localhost:4200`.

The Angular proxy sends `/api/*` requests to `http://localhost:8080`, so no direct CORS configuration is needed during local development.

## Demo limits

The cart and checkout demo uses `userId = 1`. Register or create this user in the auth/user services before testing checkout.
