# QualityForge – Demo Web Shop QA Automation Suite

![QualityForge banner](docs/assets/banner.svg)

[![Java 17](https://img.shields.io/badge/Java-17-blue)](#)
[![Selenium](https://img.shields.io/badge/Selenium-WebDriver-1f883d)](#)
[![TestNG](https://img.shields.io/badge/TestNG-7.10.2-dc2626)](#)
[![Maven](https://img.shields.io/badge/Maven-Build-c2410c)](#)
[![ExtentReports](https://img.shields.io/badge/ExtentReports-HTML%20Reports-2563eb)](#)
[![QA Automation](https://img.shields.io/badge/QA-Automation-0f766e)](#)
[![Manual Testing](https://img.shields.io/badge/Manual-Testing-7c3aed)](#)
[![API Testing](https://img.shields.io/badge/API-Testing-f97316)](#)
[![Database Testing](https://img.shields.io/badge/Database-Testing-334155)](#)

End-to-end QA portfolio project covering manual testing, Selenium UI automation, API testing documentation, database validation, Jira test management, SQL queries, and professional reporting for Tricentis Demo Web Shop.

## Project Highlights

| Area | Evidence |
| --- | --- |
| UI Automation | Java 17, Selenium WebDriver, TestNG, Maven, Page Object Model |
| Manual Testing | Test plan, scope, strategy, entry/exit criteria, risks |
| API Testing | Postman documentation link and API practice summary |
| Database Testing | SQL validation queries for customer/cart flows |
| Test Management | Sanitized Jira exports for stories, tests, bugs, and DB testing |
| Reporting | ExtentReports with screenshot capture on test failure |

## Testing Deliverables

| Deliverable | Count / Scope |
| --- | --- |
| Jira stories | 25 stories |
| Jira test cases | 55 test cases |
| Logged bugs | 6 bugs: 5 Done, 1 To Do |
| Database testing Jira items | 24 items: 20 Tests, 2 Preconditions, 1 Execution, 1 Story |
| SQL validation | Customer registration, login, newsletter, cart insertion, quantity, totals |
| Test plan | PDF plus Markdown summary |

## Architecture

```mermaid
flowchart LR
    A[TestNG Tests] --> B[Page Objects]
    B --> C[Selenium WebDriver]
    C --> D[Tricentis Demo Web Shop]
    A --> E[Test Listener]
    E --> F[ExtentReports]
    E --> G[Failure Screenshots]
    H[Manual/API/DB/Jira Docs] --> I[QA Portfolio Evidence]
```

## QA Workflow

```mermaid
flowchart LR
    A[Requirements and User Stories] --> B[Test Plan]
    B --> C[Manual Test Cases]
    C --> D[Automation Tests]
    D --> E[Execution]
    E --> F[Reports]
    F --> G[Bugs]
    G --> H[Retesting]
```

## Folder Structure

```text
qualityforge-demo-webshop/
├── README.md
├── LICENSE
├── .gitignore
├── pom.xml
├── testng.xml
├── src/test/java/
│   ├── pages/
│   ├── tests/
│   └── utils/
├── src/test/resources/
│   ├── config.example.properties
│   └── extent-custom.css
├── docs/
│   ├── manual-testing/
│   ├── jira/
│   ├── api-testing/
│   ├── database-testing/
│   ├── diagrams/
│   ├── screenshots/
│   ├── reports/
│   └── assets/
└── .github/workflows/maven-tests.yml
```

## Run Locally

Prerequisites:

- Java 17
- Maven
- Google Chrome

Clone and run:

```bash
git clone https://github.com/USERNAME/qualityforge-demo-webshop.git
cd qualityforge-demo-webshop
mvn clean test
```

Run headless:

```bash
mvn clean test -Dheadless=true
```

Credential-dependent login tests are skipped unless valid Demo Web Shop credentials are provided.

Windows CMD:

```bat
set DEMO_WEBSHOP_EMAIL=your_email
set DEMO_WEBSHOP_PASSWORD=your_password
mvn clean test
```

PowerShell:

```powershell
$env:DEMO_WEBSHOP_EMAIL="your_email"
$env:DEMO_WEBSHOP_PASSWORD="your_password"
mvn clean test
```

Optional runtime settings can also be passed as system properties:

```bash
mvn clean test -Dbrowser=chrome -Dheadless=true -Dbase.url=https://demowebshop.tricentis.com/
```

## Reports

ExtentReports are generated under:

```text
target/extent-reports/
```

Failure screenshots are generated under:

```text
target/screenshots/
```

Generated reports, screenshots, and Allure output are ignored from Git. See [docs/reports/README.md](docs/reports/README.md) for local report instructions.

## CI Note

GitHub Actions runs the TestNG suite headlessly against the live Demo Web Shop site. Credential-dependent tests skip automatically unless repository secrets are configured. Because the target is an external live site, occasional network or application availability issues can affect CI results.

## Documentation

- [Manual test plan PDF](docs/manual-testing/test-plan.pdf)
- [Test plan summary](docs/manual-testing/test-plan-summary.md)
- [Manual testing overview](docs/manual-testing/manual-testing-overview.md)
- [Jira summary](docs/jira/jira-summary.md)
- [API testing documentation](docs/api-testing/api-documentation.md)
- [Database testing summary](docs/database-testing/database-testing-summary.md)
- [SQL validation queries](docs/database-testing/testcases_queries.sql)
- [Implementation and validation report](CODEX_REPORT.md)

## Visual Evidence

Execution screenshots and reports are generated locally after running the suite. Curated public screenshots can be added under [docs/screenshots](docs/screenshots/) after private data is redacted.

## Security Notice

No real credentials are committed. Valid-login tests read credentials from `DEMO_WEBSHOP_EMAIL` and `DEMO_WEBSHOP_PASSWORD`, or from a local ignored `src/test/resources/config.properties` file. Jira attachment URLs and private board/invitation artifacts are excluded from the public-ready repository.

## Future Improvements

- Data-driven testing
- Parallel browser execution
- Docker or Selenium Grid execution
- API collection export
- Allure report publishing
- Test data management
