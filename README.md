# OpenCart Website Testing Project

![OpenCart Testing Project Infographic](./Infograph)

A Software Testing project covering **manual test design and execution** alongside **Selenium-based UI automation** for selected pages of the public OpenCart website.

The project combines requirements and user-story analysis, test cases, traceability, defect reporting, execution summaries, and an automated regression suite built with Java, Selenium WebDriver, TestNG, and the Page Object Model (POM).

> **Testing target:** [OpenCart](https://www.opencart.com/)  
> **Project type:** Manual Testing + UI Test Automation  
> **Manual test documentation period:** 28 October 2026 – 5 November 2026

---

## Table of Contents

- [Project Overview](#project-overview)
- [Project Scope](#project-scope)
- [Project Deliverables](#project-deliverables)
- [Manual Testing Summary](#manual-testing-summary)
- [Automation Summary](#automation-summary)
- [Technology Stack](#technology-stack)
- [Automation Framework Design](#automation-framework-design)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Setup and Execution](#setup-and-execution)
- [Test Reports](#test-reports)
- [Scope Limitations](#scope-limitations)

---

## Project Overview

The objective of this project was to evaluate important areas of the OpenCart website from a visitor's perspective and document the observed behavior against defined requirements and acceptance criteria.

The work has two complementary parts:

1. **Manual testing:** User stories, acceptance criteria, detailed test cases, requirement traceability, execution statuses, and defect records are maintained in the combined Excel report. A separate test plan is also included in the repository.
2. **UI automation:** A Java/Maven test project uses Selenium WebDriver and TestNG to automate read-only checks across eleven OpenCart pages.

The automation suite focuses on validating page availability, visible content, navigation destinations, page elements, and selected in-page tab behavior. It does not attempt to automate every manual scenario.

## Project Scope

The manual test documentation covers four broad areas:

| Area | Examples of covered functionality |
|---|---|
| Landing Page & Features | Home page content, navigation, feature sections, and feature categories |
| Login, Register & Resources | Account login and registration UI, resource links, and related page behavior |
| Demo & Marketplace | Store/admin demo links, marketplace listings, filters, sorting, and related navigation |
| Blog & Download | Blog articles, categories, search, newsletter UI, downloads, release information, and documentation links |

The automated suite covers these eleven pages:

1. Home
2. Features
3. Demo
4. Marketplace
5. Account Registration
6. Account Login
7. Showcase
8. Contact
9. Partner Directory
10. OpenCart Blog
11. Downloads

The automation scope is intentionally read-only. It checks page content and links; it does not log in, submit registration or contact forms, submit newsletter data, or follow external links. The Features page suite also checks local tab navigation.

## Project Deliverables

### 1. Test Plan

`OpenCart_Test_Plan (2).pdf`

The repository includes a test plan document describing the testing approach and planned coverage. Refer to the PDF for the plan's original detail.

### 2. Combined Manual Testing Workbook

`OpenCart_Combined_Test_Report_Full.xlsx`

The workbook contains the following sheets:

| Sheet | Purpose |
|---|---|
| `Project_Info` | Project metadata and testing type |
| `User_Stories` | User stories, features, acceptance criteria, and modules |
| `Test_Cases` | Detailed test cases, preconditions, steps, test data, expected/actual results, status, priority, and execution cycle |
| `Traceability` | Links user stories to their related test cases |
| `Bug_Report` | Defect IDs, descriptions, reproduction steps, expected/actual results, severity, priority, and status |
| `Summary_Report` | Requirement coverage and execution summary |
| `Comments` | Additional test-case comments |

### 3. Selenium Automation Project

`Test_Project/`

A Maven-based Java project containing the Page Object classes, TestNG test classes, suite configuration, and generated Surefire/TestNG reports.

### 4. Automated Test Case Documentation

`Test_Project/TEST-CASES-REPORT.md`

Documents the automated checks by page, including test IDs, test type, test objective, and the behavior being verified.

---

## Manual Testing Summary

The combined workbook contains the following documented records:

| Metric | Recorded total |
|---|---:|
| User stories | 88 |
| Test cases | 481 |
| Defect records | 48 |

### Test case execution status

The workbook uses both `Pass` and `Passed` as passing status labels. They are grouped together below without changing the original workbook.

| Status | Count |
|---|---:|
| Passed (`Pass` + `Passed`) | 434 |
| Failed | 45 |
| Rejected | 2 |
| **Total** | **481** |

### Defect report status

The workbook contains **48 defect records**. Of these, **35 records have severity and status fields populated**, and all 35 are marked `New`. The remaining 13 records have an ID and title but incomplete defect metadata in the workbook.

The defect log includes issues related to areas such as:

- Blog newsletter validation and subscription feedback
- Download and release-notes navigation
- Login and registration behavior
- Landing page content, links, and presentation
- Marketplace filters and search behavior
- Demo access and documentation links

These are recorded findings from the workbook, not claims that the issues remain present on the live website today.

---

## Automation Summary

The Maven test report included in the project records the following execution:

<details>
<summary><strong>Latest included automation result</strong></summary>

| Metric | Result |
|---|---:|
| Automated tests | 65 |
| Passed | 65 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |

The included Surefire report records this run on **6 December 2026**. Results describe that recorded execution and may differ on a later run if the website or test environment changes.

</details>

### Automated coverage by page

| Page | Main checks |
|---|---|
| Home | Page loading, hero content, primary links, feature section, marketplace/cloud sections, awards, and navigation |
| Features | Page loading, feature categories, default content, administration content, tab switching, and navigation |
| Demo | Page loading, Store Front and Administration destinations, demo cards, access notice, documentation link, and navigation |
| Marketplace | Page loading, search controls, categories, extension cards, license filters, version/sort options, and navigation |
| Registration | Page loading, required fields, labels, country options, registration form configuration, and navigation |
| Login | Page loading, email/password fields, login form configuration, password recovery, registration, and navigation |
| Showcase | Page loading, success stories, carousel indicators, store cards, categories, and navigation |
| Contact | Page loading, contact fields, reason options, support email, office information, and support/navigation links |
| Partner Directory | Page loading, partner cards, directory filters, application link, pagination, and navigation |
| Blog | Page loading, article cards, categories, search/newsletter/trending UI, pagination, and navigation |
| Downloads | Page loading, latest release link, version/release information, installation guide, suggested extensions, and navigation |

The suite uses TestNG groups:

- `critical`
- `happy`
- `regression`

## Technology Stack

| Technology | Use in this project |
|---|---|
| Java 21 | Automation programming language |
| Maven | Project build and dependency management |
| Selenium WebDriver 4.54.0 | Browser automation |
| TestNG 7.11.0 | Test execution, annotations, assertions, and groups |
| Microsoft Edge | Browser used by the automation setup |
| Page Object Model (POM) | Separation of page locators/actions from test assertions |
| Maven Surefire 3.5.4 | Test execution and report generation |

## Automation Framework Design

The automation code follows the Page Object Model:

- **Page classes** keep page-specific locators and helper methods.
- **Test classes** contain test scenarios and TestNG assertions.
- **`BaseTest`** manages the Edge WebDriver lifecycle for each test class.
- **`testng.xml`** defines the suite and lists the eleven page test classes.

### Browser and wait configuration

- Microsoft Edge is started through Selenium's `EdgeDriver`.
- The page-load strategy is set to `EAGER`.
- The browser window is configured to `1440 × 1000`.
- Implicit waits are set to zero.
- Page objects use explicit `WebDriverWait` waits (up to 20 seconds) for page content and tab changes.
- No fixed sleeps are used in the documented wait strategy.
- Headless execution is supported through the Maven `headless` system property.

---

## Project Structure

```text
NHA-5-199/
├── OpenCart_Test_Plan (2).pdf
├── OpenCart_Combined_Test_Report_Full.xlsx
└── Test_Project/
    ├── pom.xml
    ├── TEST-CASES-REPORT.md
    ├── src/
    │   ├── main/
    │   │   └── java/
    │   │       └── org/example/
    │   │           └── Main.java
    │   └── test/
    │       ├── java/
    │       │   └── org/example/
    │       │       ├── pages/
    │       │       │   ├── BlogPage.java
    │       │       │   ├── ContactPage.java
    │       │       │   ├── DemoPage.java
    │       │       │   ├── DownloadPage.java
    │       │       │   ├── FeaturePage.java
    │       │       │   ├── HomePage.java
    │       │       │   ├── LoginPage.java
    │       │       │   ├── MarketplacePage.java
    │       │       │   ├── PartnerPage.java
    │       │       │   ├── RegisterPage.java
    │       │       │   └── ShowcasePage.java
    │       │       └── tests/
    │       │           ├── BaseTest.java
    │       │           ├── BlogPageTest.java
    │       │           ├── ContactPageTest.java
    │       │           ├── DemoPageTest.java
    │       │           ├── DownloadPageTest.java
    │       │           ├── FeaturePageTest.java
    │       │           ├── HomePageTest.java
    │       │           ├── LoginPageTest.java
    │       │           ├── MarketplacePageTest.java
    │       │           ├── PartnerPageTest.java
    │       │           ├── RegisterPageTest.java
    │       │           └── ShowcasePageTest.java
    │       └── resources/
    │           └── testng.xml
    └── target/
        └── surefire-reports/   # Generated test reports (when present)
```

`target/` is generated Maven output. It is not required as source code and may be recreated by running the tests.

## Prerequisites

Before running the automation suite, install:

- JDK 21 or newer
- Apache Maven
- Microsoft Edge
- An active internet connection to access the public OpenCart website

Check the installations:

```bash
java -version
mvn -version
```

## Setup and Execution

### 1. Clone the repository

```bash
git clone https://github.com/nhahub/NHA-5-199.git
cd NHA-5-199/Test_Project
```

### 2. Run the automated test suite

```bash
mvn clean test
```

### 3. Run in headless mode

```bash
mvn clean test -Dheadless=true
```

By default, the browser runs in headed mode. The headless option is useful for environments where a visible browser window is not available.

### 4. View the generated reports

After execution, open:

```text
target/surefire-reports/index.html
target/surefire-reports/emailable-report.html
```

The report directory also contains XML results for the suite and individual test classes.

---

## Test Reports

Use the repository deliverables to review the testing work:

- **Test plan:** `OpenCart_Test_Plan (2).pdf`
- **Manual test cases, execution, traceability, and defect log:** `OpenCart_Combined_Test_Report_Full.xlsx`
- **Automation test case descriptions:** `Test_Project/TEST-CASES-REPORT.md`
- **Automation execution output:** `Test_Project/target/surefire-reports/` (when generated or included)

The Excel workbook is the source for the manual testing totals in this README. The Surefire XML report is the source for the included 65-test automation result.

## Scope Limitations

- The automation suite validates selected public website pages and UI behavior; it is not a full end-to-end test of the OpenCart commerce platform.
- Automated tests are read-only. They do not submit forms, authenticate, create accounts, or send newsletter/contact data.
- External destinations are checked as links where applicable; the suite does not validate the full behavior of those external websites.
- Execution depends on the availability and current behavior of the public OpenCart website, Microsoft Edge, and the local Java/Maven environment.
- Manual test case statuses and defect records reflect the workbook's recorded test cycle. They should not be interpreted as a current live-site audit.

---

**Repository:** https://github.com/nhahub/NHA-5-199
