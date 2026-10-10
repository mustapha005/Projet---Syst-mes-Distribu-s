# E-Bank - Mustapha Aarab

Distributed banking application personalized and maintained by **Mustapha Aarab** ([mustapha005](https://github.com/mustapha005)).

Imported from the supplied `e-bank-ms-app-master.zip` archive. The project combines Spring microservices, service discovery, an API gateway, an Angular interface, and an AI banking assistant.

Repository: [https://github.com/mustapha005/Projet---Syst-mes-Distribu-s](https://github.com/mustapha005/Projet---Syst-mes-Distribu-s)

| Component | Purpose | Default port |
| --- | --- | --- |
| `discoveryservice` | Eureka service registry | 8761 |
| `customerservice` | Customer API and MCP tools | 8056 |
| `ebankservice` | Bank account API and MCP tools | 8057 |
| `gatewayservice` | API routing and CORS | 9999 |
| `ebankbot` | Banking assistant, Telegram and Discord adapters | 8058 |
| `angular-front` | Accounts and chatbot interface | 4200 |

The application Java namespaces and Maven group IDs use `com.mustaphaaarab`. The browser title, navigation label, npm author, Maven developer details, and a sample customer use Mustapha Aarab's name.

## Build and run

Use Java 21, Maven, Node.js, and npm. From the repository root:

```shell
mvn -B -ntp -DskipTests package
npm --prefix angular-front ci
npm --prefix angular-front run build
```

The Maven reactor includes all five backend services. External AI and messaging services require your own credentials; set the variables listed in [`.env.example`](.env.example) in your shell or IDE.

See [setup and configuration](docs/SETUP.md) for startup order, platform-specific commands, and verification limits. See the [frontend guide](angular-front/README.md) for Angular commands.

## Included third-party material

The archive also includes Spring AI sources under `org/` and their original Maven metadata under `META-INF/`. These files are preserved with their original authorship and copyright notices. They sit outside the application Maven source roots. See [third-party notices](THIRD_PARTY_NOTICES.md).
