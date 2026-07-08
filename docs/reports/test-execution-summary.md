# Test Execution Summary

Latest local validation run for **QualityForge - Demo Web Shop QA Automation Suite**.

## Result

| Metric | Count |
| --- | ---: |
| Total TestNG tests | 16 |
| Passed tests | 14 |
| Failed tests | 0 |
| Skipped tests | 2 |
| Errors | 0 |
| Duration | 92.29 seconds |

## Generated Evidence

| Evidence | Path |
| --- | --- |
| ExtentReports HTML | `target/extent-reports/extent-report-2026-07-08_00-20-53.html` |
| Surefire reports | `target/surefire-reports/` |
| Curated live screenshots | `docs/screenshots/live-homepage.png`, `docs/screenshots/login-page.png`, `docs/screenshots/search-results.png` |
| Failure screenshots | `target/screenshots/` when failures occur |

No failure screenshots were generated in the latest run because the suite completed with zero failures and zero errors.

## Run Locally

```bash
mvn clean test
```

If Maven is not on `PATH` on this Windows machine, use IntelliJ IDEA's bundled Maven:

```powershell
& 'C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.1.3\plugins\maven\lib\maven3\bin\mvn.cmd' clean test
```

## Run Headless

```bash
mvn clean test -Dheadless=true
```

## Credential-Dependent Tests

Valid login and logout tests are skipped unless these environment variables are set:

```text
DEMO_WEBSHOP_EMAIL
DEMO_WEBSHOP_PASSWORD
```

The visual evidence screenshots do not require credentials and use only public Demo Web Shop pages.
