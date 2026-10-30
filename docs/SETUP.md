# E-Bank setup - Mustapha Aarab

## Prerequisites

- Java 21, as declared in the supplied Maven projects.
- Maven and network access to resolve the versions pinned in the supplied POMs.
- Node.js and npm for the Angular 19 frontend.

The Maven and Spring dependency versions supplied in the archive are retained. The parent reactor lists all five backend services. Root-level `src/` files are preserved from the archive; the root project has `pom` packaging and does not run as a sixth service.

## Credentials

The chatbot reads `GROQ_API_KEY`, `DISCORD_BOT_TOKEN`, and `TELEGRAM_BOT_TOKEN` from the environment. `TELEGRAM_BOT_USERNAME` should match the username of your registered Telegram bot.

`.env.example` is a template. Maven and Spring Boot do not load `.env` automatically. Set variables in the same terminal used to start `ebankbot`, or configure them in your IDE.

PowerShell example (replace the placeholders with your own values):

```powershell
$env:GROQ_API_KEY = '<your-groq-api-key>'
$env:DISCORD_BOT_TOKEN = '<your-discord-bot-token>'
$env:TELEGRAM_BOT_TOKEN = '<your-telegram-bot-token>'
$env:TELEGRAM_BOT_USERNAME = '<your-registered-bot-username>'
mvn -f ebankbot/pom.xml spring-boot:run
```

Keep real credentials out of tracked files. The import replaces the credential values from the archive with environment references before creating any commits. If those original values are live credentials, rotate them with their providers.

## Startup order

Run each command in a separate terminal from the repository root:

1. `mvn -f discoveryservice/pom.xml spring-boot:run`
2. `mvn -f customerservice/pom.xml spring-boot:run`
3. `mvn -f ebankservice/pom.xml spring-boot:run`
4. `mvn -f gatewayservice/pom.xml spring-boot:run`
5. `mvn -f ebankbot/pom.xml spring-boot:run` with the environment variables above.
6. `npm --prefix angular-front ci`, then `npm --prefix angular-front start`.

Open http://localhost:4200/accounts or http://localhost:4200/bot. Eureka is available at http://localhost:8761. Account data is requested through http://localhost:9999/EBANKSERVICE/accounts and chatbot requests use `/EBANKBOT/chat` or `/EBANKBOT/chatStream`.

The supplied services use in-memory H2 databases. Customer and account demo data is recreated on startup. One sample customer is named Mustapha Aarab and demo email addresses use `example.com`.

## Verification

```shell
mvn -B -ntp -DskipTests package
npm --prefix angular-front run build
npm --prefix angular-front test -- --watch=false --browsers=ChromeHeadless
```

The Maven package command compiles application and test sources but skips test execution. Full backend context tests and an end-to-end banking/chatbot check require the service dependencies and messaging/AI configuration. A frontend build alone does not verify those integrations.
