# Test Plan Summary

## Project

Tricentis Demo Web Shop QA validation and automation portfolio project.

## Scope

The test plan covers core e-commerce workflows:

- User registration
- Login and logout
- Product search
- Cart add, update, and remove actions
- Checkout and order confirmation coverage in manual scope
- Defect logging and retesting through Jira exports

## In Scope

- Functional manual test design for customer-facing flows
- Selenium TestNG automation for login, registration, search, and cart
- SQL query validation for customer and cart persistence
- API practice documentation through a Postman documentation link
- ExtentReports output with screenshots on automation failures

## Out of Scope

- Payment gateway integration
- Production performance testing
- Security penetration testing
- Real customer data validation
- Private Jira board access and private attachment publishing

## Strategy

The project uses a layered QA approach. Manual testing defines expected behavior and risk areas, UI automation validates repeatable browser scenarios, database testing confirms backend persistence, and Jira exports provide traceability between stories, tests, bugs, and execution evidence.

## Entry Criteria

- Test environment is reachable
- Core user stories and acceptance criteria are available
- Browser and Java/Maven toolchain are installed
- Test data is prepared or generated dynamically

## Exit Criteria

- Critical test scenarios are executed
- High-priority defects are logged and reviewed
- Automation suite can run with `mvn clean test`
- Reports and screenshots are generated locally
- Public repository contains no credentials or private Jira attachments

## Environment

- Application: Tricentis Demo Web Shop
- Browser: Google Chrome
- Automation: Java 17, Selenium WebDriver, TestNG, Maven
- Reporting: ExtentReports
- Database practice target: OpenCart-style local schema

## Risks and Dependencies

- The live Demo Web Shop site can introduce network-related flakiness.
- Valid-login tests require credentials supplied through environment variables.
- Database queries depend on a local OpenCart-style schema and are documented as validation evidence, not executed by the UI automation suite.
