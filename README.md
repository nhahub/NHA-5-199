<div align="center">

<img src="assets/banner.svg" alt="OpenCart Website Testing: Manual QA, Automation, API, Database and AI Evaluation" width="100%"/>

<br/>

<img src="C:\Users\reals\OneDrive\Desktop\Depi Testing Project\assets\Infograph.png" alt="OpenCart Website Testing Project Infographic" width="100%"/>

<br/><br/>

![Automation](https://img.shields.io/badge/Automation-65%2F65%20passing-2EA44F?style=for-the-badge&logo=selenium&logoColor=white)
![API](https://img.shields.io/badge/API-44%2F55%20passing-F26B3A?style=for-the-badge&logo=postman&logoColor=white)
![DB](https://img.shields.io/badge/Database-8%2F8%20checks-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![DEPI](https://img.shields.io/badge/DEPI-Software%20Testing-6A1FC4?style=for-the-badge)

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.54.0-43B02A?style=for-the-badge&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.11.0-FF6A00?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Postman](https://img.shields.io/badge/Postman-API%20Testing-FF6C37?style=for-the-badge&logo=postman&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![DeepEval](https://img.shields.io/badge/DeepEval-AI%20Evaluation-0A66C2?style=for-the-badge)

<br/>

**We didn't just click around OpenCart.**
**We wrote the rulebook, hunted the bugs, and automated the proof.**

<br/>

🎯 [Overview](#-project-overview) &nbsp;·&nbsp; 🧭 [Workflow](#-testing-workflow) &nbsp;·&nbsp; 🧪 [Manual](#-manual-testing) &nbsp;·&nbsp; 🤖 [Automation](#-ui-automation) &nbsp;·&nbsp; 🔌 [API](#-api-testing) &nbsp;·&nbsp; 🗄️ [Database](#️-database-testing) &nbsp;·&nbsp; 🧠 [DeepEval](#-ai-evaluation-with-deepeval) &nbsp;·&nbsp; 🚀 [Run it](#-getting-started) &nbsp;·&nbsp; 📦 [Deliverables](#-deliverables) &nbsp;·&nbsp; 🚧 [Fine print](#-fine-print)

</div>

<br/>

<img src="assets/divider.svg" alt="" width="100%"/>

## 🎯 Project Overview

This project puts **[OpenCart](https://www.opencart.com/)** through a complete quality cycle, from reading requirements to shipping a regression suite anyone can run with one command. It was built by the **3EISH W JAVA TEAM** for the **Digital Egypt Pioneers Initiative (DEPI)**, Software Testing track.

<div align="center">
<table>
<tr>
<td align="center" width="14%"><h1>88</h1><b>User Stories</b></td>
<td align="center" width="14%"><h1>481</h1><b>Manual Test Cases</b></td>
<td align="center" width="14%"><h1>48</h1><b>Defect Records</b></td>
<td align="center" width="14%"><h1>65</h1><b>Automated Tests</b></td>
<td align="center" width="14%"><h1>55</h1><b>API Test Cases</b></td>
<td align="center" width="14%"><h1>8</h1><b>Database Checks</b></td>
<td align="center" width="14%"><h1>20</h1><b>DeepEval Samples</b></td>
</tr>
</table>
</div>

### The problem and our answer

|                           |                                                                                                                                |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------ |
| **Problem**               | An e-commerce platform is complex. Without a reliable test process, defects and broken features reach users.                   |
| **Solution**              | A layered strategy: manual testing, UI automation, API testing, database testing, and structured defect tracking.              |
| **Target**                | [opencart.com](https://www.opencart.com/), 11 public pages for the UI work, plus a simulated OpenCart database for SQL testing |
| **Manual testing window** | 28 October 2026 → 5 November 2026                                                                                              |
| **Latest automation run** | 6 December 2026: 65 tests, 0 failures, about 47 seconds                                                                        |

### Testing layers at a glance

| Layer                | Tool                             | Scale                                      | Result                              |
| -------------------- | -------------------------------- | ------------------------------------------ | ----------------------------------- |
| 🧪 **Manual**        | Excel workbook, Jira             | 88 user stories, 481 test cases            | 434 passed · 45 failed · 2 rejected |
| 🤖 **UI automation** | Java 21, Selenium, TestNG, Maven | 65 tests on 11 pages                       | 65 passed                           |
| 🔌 **API**           | Postman                          | 55 test cases across 8 modules             | 44 passed · 3 failed · 8 blocked    |
| 🗄️ **Database**      | MySQL + SQL                      | 4 tables, 8 data checks, 4 integrity rules | 8 of 8 checks passed                |
| 🧠 **AI evaluation** | DeepEval + Gemini                | 20 sampled test cases                      | 4 pass · 16 flagged for review      |

<br/>

## 🧭 Testing Workflow

Humans find what's _wrong_; automation guards what's _right_.

```mermaid
flowchart LR
    A["📝 PLAN<br/>Requirements and<br/>user stories"] --> B["✏️ DESIGN<br/>481 test cases and<br/>traceability"]
    B --> C["▶️ EXECUTE<br/>Manual cycle<br/>434 passed"]
    C --> D["🤖 AUTOMATE<br/>65 Selenium tests<br/>100% passed"]
    D --> E["🔌 EXTEND<br/>API and database<br/>testing"]
    E --> F["📊 REPORT<br/>Results and<br/>48 defect records"]

    classDef plan fill:#e6f0ff,stroke:#2a64cf,color:#0f2a66,stroke-width:2px
    classDef run fill:#efe6ff,stroke:#7b35b8,color:#2d1060,stroke-width:2px
    classDef done fill:#e3f8ea,stroke:#22a447,color:#0b4a22,stroke-width:2px
    class A,B plan
    class C,D,E run
    class F done
```

<br/>

<img src="assets/divider.svg" alt="" width="100%"/>

## 🧪 Manual Testing

### Execution scoreboard

```mermaid
%%{init: {'theme':'base','themeVariables': {'pie1':'#2fb85a','pie2':'#e8434c','pie3':'#9aa3b2','pieTitleTextSize':'18px','pieSectionTextColor':'#ffffff'}}}%%
pie showData title Manual execution, 481 test cases
    "Passed (90.2%)" : 434
    "Failed (9.4%)" : 45
    "Rejected (0.4%)" : 2
```

> [!NOTE]
> The workbook uses both `Pass` (172) and `Passed` (262) as passing labels. They are grouped together here without modifying the original workbook.

### Coverage by module

All 88 user stories are covered, and every test case is linked to a user story.

| Module                      | 📖 User stories | 🧾 Test cases |
| --------------------------- | --------------: | ------------: |
| Landing Page & Features     |              33 |           191 |
| Login, Register & Resources |              30 |           102 |
| Demo & Marketplace          |              15 |           136 |
| Blog & Download             |              10 |            52 |
| **Total**                   |          **88** |       **481** |

### 🐞 Defect management

48 defect records were logged. 35 carry full severity, priority and status metadata; the other 13 have an ID and title but incomplete fields.

|              | 🔴 High | 🟠 Medium | 🟢 Low | ⚪ Not filled in |
| ------------ | ------: | --------: | -----: | ---------------: |
| **Severity** |       2 |         9 |     24 |               13 |
| **Priority** |       6 |         9 |     20 |               13 |

All 35 fully documented defects are in `New` status. They cover newsletter validation and subscription feedback, download and release-notes navigation, login and registration behavior, landing page content and links, marketplace filters and search, and demo access and documentation links. User stories were also tracked in Jira.

> [!IMPORTANT]
> These are findings recorded during the 28 Oct to 5 Nov 2026 test cycle. They are not claims that each issue is still present on the live website today.

<details>
<summary><b>📒 What's inside the manual workbook?</b></summary>

<br/>

`OpenCart_Combined_Test_Report_Full.xlsx` contains seven sheets:

| Sheet            | Purpose                                                                                         |
| ---------------- | ----------------------------------------------------------------------------------------------- |
| `Project_Info`   | Project metadata and testing type                                                               |
| `User_Stories`   | User stories, features, acceptance criteria, and modules                                        |
| `Test_Cases`     | Preconditions, steps, test data, expected and actual results, status, priority, execution cycle |
| `Traceability`   | Maps every user story to its linked test cases                                                  |
| `Bug_Report`     | Defect IDs, reproduction steps, expected vs actual results, severity, priority, status          |
| `Summary_Report` | Requirement coverage and execution summary                                                      |
| `Comments`       | Additional test-case comments                                                                   |

</details>

<br/>

<img src="assets/divider.svg" alt="" width="100%"/>

## 🤖 UI Automation

A Maven project built on **Java 21 + Selenium WebDriver + TestNG**, structured with the **Page Object Model**: locators live in page classes, assertions live in tests.

### How the suite is wired

```mermaid
flowchart TB
    S["📄 testng.xml<br/>OpenCart Page Test Suite"] --> T["🧪 11 test classes<br/>65 TestNG tests"]
    T -- extends --> B["🧱 BaseTest<br/>browser lifecycle"]
    T -- uses --> P["📐 11 Page Objects<br/>locators and page state"]
    B --> E["🌐 Edge · Chrome · Firefox<br/>EAGER load, 1440 x 1000"]
    P --> E
    E --> O["🛒 opencart.com<br/>public pages, read-only"]

    classDef a fill:#e6f0ff,stroke:#2a64cf,color:#0f2a66,stroke-width:2px
    classDef b fill:#efe6ff,stroke:#7b35b8,color:#2d1060,stroke-width:2px
    classDef c fill:#e3f8ea,stroke:#22a447,color:#0b4a22,stroke-width:2px
    class S,T a
    class B,P b
    class E,O c
```

### 65 tests across 11 pages

```text
Home          ███████  7
Features      ██████   6
Demo          ██████   6
Marketplace   ███████  7
Registration  █████    5
Login         █████    5
Showcase      ██████   6
Contact       █████    5
Partner Dir.  ██████   6
Blog          ██████   6
Downloads     ██████   6
              ──────────────────────
              65 tests · 0 failures
```

Every test carries a TestNG group so you can slice the suite by intent:

| Group           | Meaning                                                       |
| --------------- | ------------------------------------------------------------- |
| 🔴 `critical`   | The page loads and its key destinations are right             |
| 🟢 `happy`      | Expected content and elements are all there                   |
| 🔵 `regression` | Navigation, filters, and sections that must not quietly break |

### 🌐 Cross-browser support

`BaseTest` accepts a `browser` parameter (`edge` by default, plus `chrome` and `firefox`). A second suite, `testng-crossbrowser.xml`, runs the same 11 test classes on **Edge, Chrome and Firefox in parallel** (3 threads). See [Getting started](#-getting-started) for the command.

<details>
<summary><b>🔬 Page-by-page coverage</b></summary>

<br/>

| Page                  | What the tests verify                                                                                             |
| --------------------- | ----------------------------------------------------------------------------------------------------------------- |
| **Home**              | Page load, hero content, primary links, feature section, marketplace and cloud sections, awards, navigation       |
| **Features**          | Page load, feature categories, default content, administration content, tab switching, navigation                 |
| **Demo**              | Page load, Store Front and Administration destinations, demo cards, access notice, documentation link, navigation |
| **Marketplace**       | Page load, search controls, categories, extension cards, license filters, version and sort options, navigation    |
| **Registration**      | Page load, required fields, labels, country options, form configuration, navigation                               |
| **Login**             | Page load, email and password fields, form configuration, password recovery, registration link, navigation        |
| **Showcase**          | Page load, success stories, carousel indicators, store cards, categories, navigation                              |
| **Contact**           | Page load, contact fields, reason options, support email, office information, support and navigation links        |
| **Partner Directory** | Page load, partner cards, directory filters, application link, pagination, navigation                             |
| **Blog**              | Page load, article cards, categories, search, newsletter and trending UI, pagination, navigation                  |
| **Downloads**         | Page load, latest release link, version and release info, installation guide, suggested extensions, navigation    |

Full test IDs and objectives: [`Test_Project/TEST-CASES-REPORT.md`](./Test_Project/TEST-CASES-REPORT.md)

</details>

<details>
<summary><b>⏱️ Browser and wait strategy</b></summary>

<br/>

- The page-load strategy is set to `EAGER` for every browser.
- The window is fixed at `1440 × 1000` for consistent layouts.
- Implicit waits are **zero**. Page objects use explicit `WebDriverWait` (up to 20 seconds) for page content and tab changes.
- No fixed sleeps anywhere in the documented wait strategy.
- `BaseTest` starts one browser per test class and always quits it afterwards (`@AfterClass(alwaysRun = true)`).
- Headless mode is one flag away: `-Dheadless=true`.

</details>

<br/>

<img src="assets/divider.svg" alt="" width="100%"/>

## 🔌 API Testing

API test cases were designed from an **OpenCart Postman collection**, driven by one base URL variable (`{{site_url}}`), with a test script per request that checks status code, response time and content type.

| Module       |  Total |   Pass |  Fail | Blocked |  Pass % |
| ------------ | -----: | -----: | ----: | ------: | ------: |
| Login        |      7 |      4 |     2 |       1 |     57% |
| Register     |      6 |      5 |     0 |       1 |     83% |
| Demo         |      5 |      4 |     0 |       1 |     80% |
| Marketplace  |      8 |      7 |     0 |       1 |     88% |
| Blog         |      6 |      5 |     0 |       1 |     83% |
| Download     |      6 |      5 |     0 |       1 |     83% |
| Landing Page |     10 |      8 |     1 |       1 |     80% |
| Features     |      7 |      6 |     0 |       1 |     86% |
| **Total**    | **55** | **44** | **3** |   **8** | **80%** |

The suite mixes 46 positive and 9 negative cases, using `GET` (42), `HEAD` (8) and `POST` (5) requests.

**Notable findings**

- **Slow error responses:** `LOG-03` (invalid credentials) and `LOG-04` (empty credentials) return `200` but take about 9.5 seconds, above the 3-second limit.
- **Missing resource:** `LP-07` (open sitemap) returns `404`.
- **Blocked:** all 8 `HEAD` requests (one per module) were rejected with `403 Forbidden`, so they could not be verified.

📄 Details: [`OpenCart_API_Test_Cases.xlsx`](./OpenCart_API_Test_Cases.xlsx) (sheets: `Summary`, `Test Cases`, `Variables`)

<br/>

<img src="assets/divider.svg" alt="" width="100%"/>

## 🗄️ Database Testing

`opencart.com` is a hosted public website, so its real database isn't accessible. Instead, the team **rebuilt OpenCart's core data model in MySQL** and tested it directly with SQL.

```mermaid
erDiagram
    oc_customer ||--o{ oc_order : places
    oc_order ||--|{ oc_order_product : contains
    oc_product ||--o{ oc_order_product : "appears in"

    oc_customer {
        int customer_id PK
        string firstname
        string lastname "NOT NULL"
        string email "UNIQUE"
        string telephone
        string password "SHA2-256"
    }
    oc_order {
        int order_id PK
        int customer_id FK
        decimal total
        date date_added
    }
    oc_order_product {
        int order_product_id PK
        int order_id FK
        int product_id FK
        int quantity
        decimal price
        decimal total
    }
    oc_product {
        int product_id PK
        string name
        string model
        decimal price
        int quantity
        int status
    }
```

**Seed data:** 3 customers, 3 products, 2 orders and 3 order lines. Passwords are stored as SHA2-256 hashes (64 characters), never plain text.

### Integrity rules: does the database say no?

| Rule                     | Behavior verified                                           |
| ------------------------ | ----------------------------------------------------------- |
| Foreign key (child row)  | An order for customer `999`, who doesn't exist, is rejected |
| Foreign key (parent row) | A customer who still has orders can't be deleted            |
| `NOT NULL`               | A customer without a last name is rejected                  |
| `UNIQUE`                 | A second account with an existing email is rejected         |

### Data checks: 8 of 8 passed

| ID    | Check                                      | Expected | Actual | Status |
| ----- | ------------------------------------------ | :------: | :----: | :----: |
| DB-01 | Number of tables                           |    4     |   4    |   ✅   |
| DB-02 | No duplicate emails                        |    0     |   0    |   ✅   |
| DB-03 | Passwords are hashed (not plain text)      |    0     |   0    |   ✅   |
| DB-04 | Order total equals the sum of its products |    0     |   0    |   ✅   |
| DB-05 | No orphan orders                           |    0     |   0    |   ✅   |
| DB-06 | No negative stock                          |    0     |   0    |   ✅   |
| DB-07 | Seed customer count                        |    3     |   3    |   ✅   |
| DB-08 | Stock decreased after order (iPhone 15)    |    49    |   49   |   ✅   |

📄 The SQL is linked from [`Database Testing.pdf`](./Database%20Testing.pdf).

<br/>

<img src="assets/divider.svg" alt="" width="100%"/>

## 🧠 AI Evaluation with DeepEval

To check the quality of the _test cases themselves_, a **stratified sample of 20 of the 481 cases** (5 per module) was scored with [DeepEval](https://github.com/confident-ai/deepeval), using Gemini as the judge. Each case is scored from 0 to 1, with a reason, on two custom G-Eval metrics:

| Metric                   | Question it answers                                                                                                      |
| ------------------------ | ------------------------------------------------------------------------------------------------------------------------ |
| **Correctness**          | Is the case clear and executable? Clear preconditions and steps, usable data, and a specific, observable expected result |
| **Requirement coverage** | Do the steps and expected result actually exercise the linked user story and acceptance criteria?                        |

A score of **0.7 or higher is accepted**; anything lower flags the case for review.

**Result:** 4 cases passed and 16 were flagged for review.

> [!NOTE]
> DeepEval scores how well a test case is _written_. It does not run the test on opencart.com, so a score is not proof that a feature works. Scores are LLM-judge estimates. Seven cases were scored in an earlier run whose judge reasons were not captured; the runner now saves a checkpoint after every score and can resume.

<details>
<summary><b>▶️ Re-run the evaluation</b></summary>

<br/>

```bash
python -m pip install deepeval openpyxl

# Windows PowerShell
$env:GOOGLE_API_KEY = "YOUR_API_KEY"
# macOS / Linux
export GOOGLE_API_KEY="YOUR_API_KEY"

cd Deepeval
python run_deepeval_sample.py \
  --input OpenCart_DeepEval_Sample.xlsx \
  --output OpenCart_DeepEval_Results.xlsx \
  --model gemini-3.5-flash-lite
```

Never commit your API key. Free-tier request limits may throttle the run, and free-tier content may be used by Google to improve its products, so only send data you are comfortable sharing. Method notes: [`Deepeval/README_DeepEval_Plan.md`](./Deepeval/README_DeepEval_Plan.md)

</details>

<br/>

<img src="assets/divider.svg" alt="" width="100%"/>

## 🚀 Getting Started

**You need:** JDK 21+, Apache Maven, at least one of Microsoft Edge / Chrome / Firefox, and an internet connection (the tests visit the live OpenCart site).

```bash
java -version      # should report 21 or newer
mvn -version
```

**1. Clone**

```bash
git clone https://github.com/nhahub/NHA-5-199.git
cd NHA-5-199/Test_Project
```

**2. Run the suite** (Microsoft Edge by default)

```bash
mvn clean test
```

**3. Run without a browser window**

```bash
mvn clean test -Dheadless=true
```

**4. Run on Edge, Chrome and Firefox in parallel**

```bash
mvn clean test -DsuiteFile=src/test/resources/testng-crossbrowser.xml
```

**5. Read the results**

```text
target/surefire-reports/index.html
target/surefire-reports/emailable-report.html
```

> [!TIP]
> `emailable-report.html` is a compact single-page summary, handy to attach to a message or ticket.

<br/>

## 📦 Deliverables

|     | Deliverable                                                                                          | What it is                                                           |
| --- | ---------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- |
| 📘  | [`OpenCart_Test_Plan.pdf`](./OpenCart_Test_Plan.pdf)                                                 | Test plan: objectives, scope, roles, criteria, environment, risks    |
| 📗  | [`OpenCart_Combined_Test_Report_Full.xlsx`](./OpenCart_Combined_Test_Report_Full.xlsx)               | Manual workbook: stories, cases, traceability, defects, summary      |
| ☕  | [`Test_Project/`](./Test_Project)                                                                    | Java / Selenium / TestNG automation suite                            |
| 📝  | [`TEST-CASES-REPORT.md`](./Test_Project/TEST-CASES-REPORT.md)                                        | Documentation of every automated check, by page                      |
| 🔌  | [`OpenCart_API_Test_Cases.xlsx`](./OpenCart_API_Test_Cases.xlsx)                                     | 55 API test cases with expected and actual results                   |
| 🗄️  | [`Database Testing.pdf`](./Database%20Testing.pdf)                                                   | Database testing deliverable (link to the SQL)                       |
| 🧠  | [`Deepeval/`](./Deepeval)                                                                            | DeepEval runner script, 20-case sample, results workbook, plan notes |
| 🎞️  | [`OpenCart_QA_Final_Presentation_New_Design.pptx`](./OpenCart_QA_Final_Presentation_New_Design.pptx) | Final QA presentation                                                |
| 🖼️  | [`Infograph.png`](./Infograph.png)                                                                   | One-page project infographic                                         |

<details>
<summary><b>🗂️ Project structure</b></summary>

<br/>

```text
NHA-5-199/
├── README.md
├── Infograph.png
├── OpenCart_Test_Plan.pdf
├── OpenCart_Combined_Test_Report_Full.xlsx
├── OpenCart_API_Test_Cases.xlsx
├── Database Testing.pdf
├── OpenCart_QA_Final_Presentation_New_Design.pptx
├── assets/                          # README banner, divider, infographic
├── Deepeval/
│   ├── README_DeepEval_Plan.md
│   ├── run_deepeval_sample.py
│   ├── OpenCart_DeepEval_Sample.xlsx
│   └── OpenCart_DeepEval_Results.xlsx
└── Test_Project/
    ├── pom.xml
    ├── TEST-CASES-REPORT.md
    └── src/
        ├── main/
        │   └── java/org/example/
        │       ├── Main.java
        │       └── pages/           # Page Objects (11)
        └── test/
            ├── java/org/example/
            │   ├── pages/           # Page Objects (11)
            │   └── tests/           # BaseTest + 11 test classes
            └── resources/
                ├── testng.xml                # Single-browser suite (Edge)
                └── testng-crossbrowser.xml   # Edge + Chrome + Firefox, parallel
```

`target/` is generated Maven output and is recreated every time you run the tests.

</details>

<br/>

## 🧰 Tech Stack

| Technology                    | Role                                                  |
| ----------------------------- | ----------------------------------------------------- |
| **Java 21**                   | Automation language                                   |
| **Selenium WebDriver 4.54.0** | Browser automation                                    |
| **TestNG 7.11.0**             | Annotations, assertions, groups, suite configuration  |
| **Maven + Surefire 3.5.4**    | Build, dependency management, test execution, reports |
| **Page Object Model**         | Separation of page structure and test logic           |
| **Postman**                   | API request collection and test scripts               |
| **MySQL**                     | Simulated OpenCart database and SQL checks            |
| **DeepEval + Gemini**         | AI-based scoring of test-case quality                 |
| **Excel · Jira**              | Test documentation and user-story tracking            |

<br/>

## 🚧 Fine Print

> [!WARNING]
> Please read before drawing big conclusions from the numbers.

- The UI automation validates **selected public pages and UI behavior**. It is not an end-to-end test of the whole OpenCart commerce platform.
- UI tests are **read-only**: no logging in, no creating accounts, no submitting contact, registration, or newsletter forms.
- External destinations are checked as links where applicable; the suite does not verify the behavior of those external sites.
- The database tests run against a **simulated** OpenCart schema, not OpenCart's production database.
- Blocked API cases (`HEAD` requests answered with `403`) are unverified, not passed.
- Results depend on the live OpenCart website, your browser, and your local Java and Maven setup, so a later run may differ.
- Manual statuses and defect records reflect the recorded test cycle, not a current live-site audit.
- [`OpenCart_Test_Plan.pdf`](./OpenCart_Test_Plan.pdf) describes the full planned scope (storefront and Admin Panel on a local Docker install). The results in this README cover the work actually delivered, as listed above.

<br/>

<img src="assets/divider.svg" alt="" width="100%"/>

## 👥 Team

| Role               | Name             |
| ------------------ | ---------------- |
| 🎓 Instructor      | Eng. Ahmed Essam |
| 👑 Team Leader     | Saif Mohamed     |
| 🧪 Software Tester | Malak Ramadan    |
| 🧪 Software Tester | Nada Ibrahim     |
| 🧪 Software Tester | Farida Medhat    |

<div align="center">

<br/>

### _Quality today… a more reliable tomorrow._

Built with ☕ and Java by **3EISH W JAVA TEAM** for the **Digital Egypt Pioneers Initiative**

[⭐ Repository](https://github.com/nhahub/NHA-5-199) &nbsp;·&nbsp; [🛒 OpenCart](https://www.opencart.com/) &nbsp;·&nbsp; [⬆️ Back to top](#)

<br/>

</div>
