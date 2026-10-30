# E-Bank frontend - Mustapha Aarab

Angular interface for the E-Bank distributed systems project maintained by **Mustapha Aarab** (`mustapha005`). This frontend was supplied in `e-bank-ms-app-master.zip` and originally generated with Angular CLI 19.0.7.

From this directory:

```shell
npm ci
npm start
```

Open http://localhost:4200/accounts for bank accounts or http://localhost:4200/bot for the assistant. Start the backend services and gateway first, following the [project setup guide](../docs/SETUP.md).

The existing API requests use the gateway at `http://localhost:9999`. The visible browser title and navigation label are `E-Bank | Mustapha Aarab`; the npm package is named `mustapha-aarab-ebank`.

```shell
npm run build
npm test -- --watch=false --browsers=ChromeHeadless
```

The production build is written to `dist/angular-front/`. Headless tests require Chrome or a compatible `CHROME_BIN` setting.
