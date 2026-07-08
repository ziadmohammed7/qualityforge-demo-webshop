# Reports

Reports are generated after the TestNG suite runs.

The latest curated execution summary is documented in [test-execution-summary.md](test-execution-summary.md).

## ExtentReports

```text
target/extent-reports/
```

Each run creates a timestamped HTML report.

## Failure Screenshots

```text
target/screenshots/
```

Screenshots are captured by the TestNG listener when a test fails and are attached to the Extent report.

## Git Policy

Generated report folders are ignored from Git. Commit only small, curated, redacted preview images when they add portfolio value.

## Optional Allure Usage

Raw `allure-results/` and generated `allure-report/` output are ignored. If Allure is added later, generate it locally or publish it through CI artifacts instead of committing raw report output.
