# CODEX Report

## Summary

Prepared the project as a public-ready GitHub QA portfolio repository for **QualityForge - Demo Web Shop QA Automation Suite**.

## What Was Changed

- Flattened the Maven/TestNG automation project to the repository root.
- Organized manual, Jira, API, database, report, screenshot, diagram, and asset evidence under `docs/`.
- Added a professional root `README.md` with badges, architecture diagrams, execution instructions, report guidance, security notes, and portfolio evidence links.
- Added `docs/assets/banner.svg` and Mermaid workflow diagrams under `docs/diagrams/`.
- Added `.github/workflows/maven-tests.yml` for headless CI execution and artifact upload.
- Added `LICENSE`, `.gitignore`, root `testng.xml`, and example runtime configuration.

## What Was Removed or Excluded

- Removed the need for the old nested project layout.
- Excluded generated output from version control: `target/`, `allure-results/`, `allure-report/`, `test-output/`, local screenshots, logs, IDE files, and local config/secrets.
- Excluded raw generated reports as committed evidence. Reports are generated locally or uploaded as CI artifacts.
- Kept private Jira screenshots and invitation imagery out of the README.

## Automation Fixes

- Implemented `DriverFactory` with browser selection, headless support, WebDriverManager setup, and CI-friendly Chrome options.
- Added `ConfigReader` for system property, environment variable, local config, and example config values.
- Updated `BaseTest` to use `DriverFactory` and `ConfigReader`.
- Removed hardcoded real credentials from login tests.
- Credential-dependent login/logout tests now skip clearly when `DEMO_WEBSHOP_EMAIL` and `DEMO_WEBSHOP_PASSWORD` are not set.
- Added dynamic registration data to avoid personal/static emails.
- Implemented cart page and product listing coverage for add, update quantity, and remove flows.
- Added ExtentReports output and screenshot capture on test failure.
- Made browser shutdown defensive so WebDriver cleanup noise does not fail the suite.

## Documentation Fixes

- Added Markdown summaries for manual testing, Jira evidence, API documentation, database testing, reports, and screenshot handling.
- Renamed deliverables into public-friendly lowercase/kebab-case paths.
- Sanitized Jira CSV exports by replacing private account identifiers, private attachment URLs, person names, and credential-like placeholders with neutral values.
- Preserved example-domain emails only where they are test data examples.

## Validation

Validated on Windows 11 with Java 17. Maven was not on PATH, so validation used IntelliJ IDEA's bundled Maven:

```powershell
& 'C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.1.3\plugins\maven\lib\maven3\bin\mvn.cmd' -q -DskipTests package
& 'C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.1.3\plugins\maven\lib\maven3\bin\mvn.cmd' clean test
```

Final results:

- `mvn -q -DskipTests package`: Passed
- `mvn clean test`: Passed
- TestNG summary: 15 tests, 0 failures, 0 errors, 2 skipped
- Skipped tests: credential-dependent valid login/logout scenarios because no real credentials were configured
- Extent report generated during validation: `target/extent-reports/extent-report-2026-07-07_23-27-18.html`
- Failure screenshots: none generated because the final run had no failures

Observed non-blocking warnings:

- Selenium logged CDP warnings because local Chrome 150 is newer than the Selenium 4.25.0 devtools mapping.
- Surefire warns about `forkCount=0`. This setting is kept because the current local workspace path contains a comma, which causes forked TestNG suite path parsing to fail on this machine. In a normal repo path such as `qualityforge-demo-webshop`, this can be revisited.

## Manual Verification Still Recommended

- Open the README on GitHub after pushing and confirm badge/banner/diagram rendering.
- Add curated screenshots under `docs/screenshots/` only after redacting private data.
- Set `DEMO_WEBSHOP_EMAIL` and `DEMO_WEBSHOP_PASSWORD` locally or as GitHub repository secrets to execute valid login/logout tests.
- Re-run CI after pushing because the test suite depends on the live Demo Web Shop site.

## PDF Preview Note

The requested optional test-plan preview image was skipped. No clean PDF rendering tool was available in the local shell (`pdftoppm`, ImageMagick, Ghostscript, PyMuPDF, pdf2image, and Pillow were unavailable), so the Markdown test plan summary remains the public preview.

## Git Note

This folder is not currently initialized as a Git repository, so `git status` cannot report a clean worktree yet. The project is ready for:

```bash
git init
git add .
git commit -m "Initial commit: QA automation portfolio project"
git branch -M main
git remote add origin https://github.com/USERNAME/qualityforge-demo-webshop.git
git push -u origin main
```
