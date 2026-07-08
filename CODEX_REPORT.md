# CODEX Report

## Summary

Prepared and upgraded **QualityForge - Demo Web Shop QA Automation Suite** as a public GitHub QA portfolio repository with curated visual evidence, real test execution proof, ExtentReports previews, live public-site screenshots, and a polished README gallery.

## Repository Preparation

- Confirmed the repository contains `README.md`, `pom.xml`, `testng.xml`, `src/test/java`, `docs/`, `docs/assets/banner.svg`, `docs/diagrams/`, `docs/screenshots/`, and this report.
- Confirmed the repository is initialized with Git.
- Kept generated report folders ignored by Git and committed only curated public screenshots.

## Automation Updates

- Added `src/test/java/tests/VisualEvidenceTest.java`.
- Added `VisualEvidenceTest` to `testng.xml`.
- The visual test captures only public Demo Web Shop pages:
  - Homepage
  - Login page without credentials
  - Search results for `book`
  - Empty cart page
- No real credentials or personal emails are entered by the visual evidence test.

## Screenshots Added

| Screenshot | How it was generated |
| --- | --- |
| `docs/screenshots/github-readme-overview.png` | Generated from README content and the existing banner asset. |
| `docs/screenshots/extent-report-dashboard.png` | Captured from the real generated ExtentReports HTML dashboard. |
| `docs/screenshots/extent-report-tests.png` | Captured from the real generated ExtentReports tests/details area. |
| `docs/screenshots/test-execution-summary.png` | Generated from the latest TestNG/Surefire result and execution summary. |
| `docs/screenshots/test-plan-preview.png` | Generated from `docs/manual-testing/test-plan-summary.md` as a public summary preview. |
| `docs/screenshots/jira-evidence-summary.png` | Generated from sanitized Jira summary counts. |
| `docs/screenshots/database-testing-summary.png` | Generated from database testing docs and SQL evidence scope. |
| `docs/screenshots/api-testing-summary.png` | Generated from API testing documentation without exposing private tokens. |
| `docs/screenshots/qa-workflow-diagram.png` | Recreated from `docs/diagrams/qa-workflow.mmd`. |
| `docs/screenshots/automation-framework-diagram.png` | Recreated from `docs/diagrams/automation-framework.mmd`. |
| `docs/screenshots/project-structure.png` | Generated from the current repository structure. |
| `docs/screenshots/github-actions-workflow.png` | Generated from `.github/workflows/maven-tests.yml`. |
| `docs/screenshots/live-homepage.png` | Captured by Selenium in `VisualEvidenceTest`. |
| `docs/screenshots/login-page.png` | Captured by Selenium in `VisualEvidenceTest`. |
| `docs/screenshots/search-results.png` | Captured by Selenium in `VisualEvidenceTest`. |
| `docs/screenshots/empty-cart-page.png` | Captured by Selenium in `VisualEvidenceTest`. |

## README Updates

- Added a polished **Visual Evidence** gallery near the top of the README.
- Added **Test Execution Status** with latest local validation counts.
- Added live public-page screenshot previews.
- Added **How to Generate Reports Locally**.
- Added **How to Generate Visual Evidence**.
- Linked `docs/reports/test-execution-summary.md`.

## Documentation Updates

- Added `docs/reports/test-execution-summary.md`.
- Updated `docs/reports/README.md`.
- Replaced `docs/screenshots/README.md` with a full screenshot inventory table.

## Test Results

Standard Maven was attempted first but is not available on `PATH` in this shell.

Validation used IntelliJ IDEA's bundled Maven:

```powershell
& 'C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.1.3\plugins\maven\lib\maven3\bin\mvn.cmd' clean test
```

Latest visual-evidence suite result:

- Total TestNG tests: 16
- Passed: 14
- Failed: 0
- Errors: 0
- Skipped: 2
- Duration: 92.29 seconds
- Extent report: `target/extent-reports/extent-report-2026-07-08_00-20-53.html`

The skipped tests are valid login/logout tests that require:

```text
DEMO_WEBSHOP_EMAIL
DEMO_WEBSHOP_PASSWORD
```

## PDF Preview Note

The first attempt to capture `docs/manual-testing/test-plan.pdf` through the browser was blocked by browser URL safety policy for direct local file access. Non-browser PDF renderers/libraries were then checked and were unavailable locally:

- `pdftoppm`: unavailable
- ImageMagick `magick`: unavailable
- Ghostscript `gswin64c`: unavailable
- Python `fitz` / PyMuPDF: unavailable
- Python `pdf2image`: unavailable
- Python `PIL` / Pillow: unavailable

Because no safe local PDF renderer was available, `docs/screenshots/test-plan-preview.png` is a professional summary preview generated from `docs/manual-testing/test-plan-summary.md`, not a rendered PDF page.

## Security Review

- Screenshots use public Demo Web Shop pages or generated summaries.
- No screenshots from authenticated Jira, private Postman workspaces, or private browser sessions were used.
- Jira evidence is represented by sanitized counts and summaries.
- Credential-dependent tests skip unless credentials are provided through environment variables.
- Safe documentation references to environment variable names are intentionally retained.

## Known Non-Blocking Warnings

- Selenium logs CDP warnings because local Chrome 150 is newer than the Selenium 4.25.0 devtools mapping.
- Surefire warns about `forkCount=0`. It is retained because the current local workspace path contains a comma, which caused forked TestNG suite path parsing issues in this environment.

## Manual Verification After Push

- Confirm README images render correctly on GitHub.
- Confirm GitHub Actions completes against the live Demo Web Shop site.
- Add repository secrets `DEMO_WEBSHOP_EMAIL` and `DEMO_WEBSHOP_PASSWORD` only if valid login/logout tests should run in CI.
- Review any future screenshots for emails, tokens, private Jira URLs, and private customer data before committing.

## Commands Used

```powershell
& 'C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.1.3\plugins\maven\lib\maven3\bin\mvn.cmd' clean test
```

Final validation commands to run before pushing:

```powershell
& 'C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.1.3\plugins\maven\lib\maven3\bin\mvn.cmd' -q -DskipTests package
& 'C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.1.3\plugins\maven\lib\maven3\bin\mvn.cmd' clean test
```
