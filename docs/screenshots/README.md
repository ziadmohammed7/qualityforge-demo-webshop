# Screenshots

Curated public visual evidence for the QualityForge Demo Web Shop QA portfolio. These files are safe to display in the root README and should be reviewed before every public commit.

| File | Purpose | Source |
| --- | --- | --- |
| `github-readme-overview.png` | Shows the polished README title, banner, badges, and project highlights. | Generated from README content and `docs/assets/banner.svg`. |
| `extent-report-dashboard.png` | Shows the real ExtentReports dashboard with passed, failed, and skipped results. | Captured from `target/extent-reports/extent-report-2026-07-08_00-12-07.html`. |
| `extent-report-tests.png` | Shows the real ExtentReports test/details area with passed and skipped tests. | Captured from the generated Extent report. |
| `test-execution-summary.png` | Visual summary of the latest TestNG execution result. | Generated from `target/surefire-reports/TEST-TestSuite.xml` and `docs/reports/test-execution-summary.md`. |
| `test-plan-preview.png` | Public summary preview of the manual test plan scope and strategy. | Generated from `docs/manual-testing/test-plan-summary.md` because direct PDF rendering was unavailable. |
| `jira-evidence-summary.png` | Shows sanitized Jira evidence counts. | Generated from `docs/jira/jira-summary.md`. |
| `database-testing-summary.png` | Shows database validation scope and SQL evidence. | Generated from `docs/database-testing/database-testing-summary.md` and SQL deliverables. |
| `api-testing-summary.png` | Shows API testing documentation scope without exposing private tokens. | Generated from `docs/api-testing/api-documentation.md`. |
| `qa-workflow-diagram.png` | Rendered QA workflow preview. | Recreated from `docs/diagrams/qa-workflow.mmd`. |
| `automation-framework-diagram.png` | Rendered automation architecture preview. | Recreated from `docs/diagrams/automation-framework.mmd`. |
| `project-structure.png` | Visual overview of the public repository structure. | Generated from the current repo layout. |
| `github-actions-workflow.png` | Visual CI flow for GitHub Actions. | Generated from `.github/workflows/maven-tests.yml`. |
| `live-homepage.png` | Public Demo Web Shop homepage screenshot. | Captured by `tests.VisualEvidenceTest`. |
| `login-page.png` | Public login page screenshot without entering credentials. | Captured by `tests.VisualEvidenceTest`. |
| `search-results.png` | Public search results screenshot for the safe keyword `book`. | Captured by `tests.VisualEvidenceTest`. |
| `empty-cart-page.png` | Public empty cart page screenshot. | Captured by `tests.VisualEvidenceTest`. |

## Guidelines

- Redact personal emails, tokens, private Jira URLs, and private customer data before adding new screenshots.
- Keep raw generated reports under `target/`; commit only curated images from this folder.
- Avoid screenshots from authenticated Jira, Postman, or private browser sessions unless they are fully redacted.
