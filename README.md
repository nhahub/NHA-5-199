<div align="center">

<img src="assets/banner.svg" alt="OpenCart Website Testing: Manual QA, Selenium Automation, Page Object Model" width="100%"/>

<br/>

<img src="assets/opencart_infographic.png" alt="OpenCart Testing Project Infographic" width="100%"/>

<br/><br/>

![Automation](https://img.shields.io/badge/Automation-65%2F65%20passing-2EA44F?style=for-the-badge&logo=selenium&logoColor=white)
![DEPI](https://img.shields.io/badge/DEPI-Software%20Testing-6A1FC4?style=for-the-badge)

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.54.0-43B02A?style=for-the-badge&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.11.0-FF6A00?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Edge](https://img.shields.io/badge/Edge-Browser-0078D7?style=for-the-badge&logo=microsoftedge&logoColor=white)

<br/>

**We didn't just click around OpenCart.**
**We wrote the rulebook, hunted the bugs, and automated the proof.**

<br/>

🎯 [Mission](#-mission-control) &nbsp;·&nbsp; 🧭 [Blueprint](#-the-blueprint) &nbsp;·&nbsp; 🧪 [Manual Lab](#-manual-lab) &nbsp;·&nbsp; 🤖 [Automation](#-automation-arsenal) &nbsp;·&nbsp; 🚀 [Launch Pad](#-launch-pad) &nbsp;·&nbsp; 📦 [Deliverables](#-treasure-chest) &nbsp;·&nbsp; 🚧 [Fine Print](#-fine-print)

</div>

<br/>

<img src="assets/divider.svg" alt="" width="100%"/>

## 🎯 Mission Control

<div align="center">
<table>
<tr>
<td align="center" width="20%"><h1>88</h1><b>User Stories</b></td>
<td align="center" width="20%"><h1>481</h1><b>Test Cases</b></td>
<td align="center" width="20%"><h1>48</h1><b>Defect Records</b></td>
<td align="center" width="20%"><h1>65</h1><b>Automated Tests</b></td>
<td align="center" width="20%"><h1>0</h1><b>Automation Failures</b></td>
</tr>
</table>
</div>

This project puts the public **[OpenCart](https://www.opencart.com/)** website through a full quality cycle, from reading requirements to shipping a regression suite that anyone can run with a single command.

|                              |                                                                  |
| ---------------------------- | ---------------------------------------------------------------- |
| 🎯 **Target**                | [opencart.com](https://www.opencart.com/), 11 public pages       |
| 🧭 **Approach**              | Manual test design and execution, then Selenium UI automation    |
| 📅 **Manual testing window** | 28 October 2026 → 5 November 2026                                |
| ⚡ **Latest automation run** | 6 December 2026: 65 tests, 0 failures, about 47 seconds          |
| 🏫 **Program**               | Digital Egypt Pioneers Initiative (DEPI), Software Testing track |

<br/>

## 🧭 The Blueprint

Two halves that complete each other: humans find what's _wrong_, automation guards what's _right_.

```mermaid
flowchart LR
    A["📝 PLAN<br/>Requirements and<br/>user stories"] --> B["✏️ DESIGN<br/>481 test cases<br/>and traceability"]
    B --> C["▶️ EXECUTE<br/>Manual cycle<br/>434 passed"]
    C --> D["🤖 AUTOMATE<br/>65 Selenium tests<br/>100% passed"]
    D --> E["📊 REPORT<br/>Results and<br/>48 defect records"]

    classDef plan fill:#e6f0ff,stroke:#2a64cf,color:#0f2a66,stroke-width:2px
    classDef run fill:#efe6ff,stroke:#7b35b8,color:#2d1060,stroke-width:2px
    classDef done fill:#e3f8ea,stroke:#22a447,color:#0b4a22,stroke-width:2px
    class A,B plan
    class C,D run
    class E done
```

<br/>

<img src="assets/divider.svg" alt="" width="100%"/>

## 🧪 Manual Lab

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

| Module                      | 📖 User stories | 🧾 Test cases |
| --------------------------- | --------------: | ------------: |
| Landing Page & Features     |              33 |           191 |
| Login, Register & Resources |              30 |           102 |
| Demo & Marketplace          |              15 |           136 |
| Blog & Download             |              10 |            52 |
| **Total**                   |          **88** |       **481** |

### 🐞 Defect snapshot

48 defect records were logged. 35 carry full severity and status metadata; the other 13 have an ID and title but incomplete fields.

|              | 🔴 High | 🟠 Medium | 🟢 Low | ⚪ Not filled in |
| ------------ | ------: | --------: | -----: | ---------------: |
| **Severity** |       2 |         9 |     24 |               13 |
| **Priority** |       6 |         9 |     20 |               13 |

All 35 fully documented defects are in `New` status. They cover newsletter validation and subscription feedback, download and release-notes navigation, login and registration behavior, landing page content and links, marketplace filters and search, and demo access and documentation links.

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

## 🤖 Automation Arsenal

A Maven project built on **Java 21 + Selenium WebDriver + TestNG**, structured with the **Page Object Model** so locators live in page classes and assertions live in tests.

### How the suite is wired

```mermaid
flowchart TB
    S["📄 testng.xml<br/>OpenCart Page Test Suite"] --> T["🧪 11 test classes<br/>65 TestNG tests"]
    T -- extends --> B["🧱 BaseTest<br/>browser lifecycle"]
    T -- uses --> P["📐 11 Page Objects<br/>locators and page state"]
    B --> E["🌐 Microsoft Edge<br/>EAGER load, 1440 x 1000"]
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

Every test is tagged with a TestNG group so you can slice the suite by intent:

| Group           | Meaning                                                       |
| --------------- | ------------------------------------------------------------- |
| 🔴 `critical`   | The page loads and its key destinations are right             |
| 🟢 `happy`      | Expected content and elements are all there                   |
| 🔵 `regression` | Navigation, filters, and sections that must not quietly break |

### 🧰 Tech stack

| Technology                    | Role                                                  |
| ----------------------------- | ----------------------------------------------------- |
| **Java 21**                   | Automation language                                   |
| **Selenium WebDriver 4.54.0** | Browser automation                                    |
| **TestNG 7.11.0**             | Annotations, assertions, groups, suite config         |
| **Maven + Surefire 3.5.4**    | Build, dependency management, test execution, reports |
| **Microsoft Edge**            | Target browser (headed or headless)                   |
| **Page Object Model**         | Clean separation of page structure and test logic     |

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

- Edge starts through Selenium's `EdgeDriver`, with the page-load strategy set to `EAGER`.
- The window is fixed at `1440 × 1000` for consistent layouts.
- Implicit waits are **zero**. Page objects use explicit `WebDriverWait` (up to 20 seconds) for page content and tab changes.
- No fixed sleeps anywhere in the documented wait strategy.
- `BaseTest` starts one browser per test class and always quits it afterwards (`@AfterClass(alwaysRun = true)`).
- Headless mode is one flag away: `-Dheadless=true`.

</details>

<br/>

<img src="assets/divider.svg" alt="" width="100%"/>

## 🚀 Launch Pad

**You need:** JDK 21+, Apache Maven, Microsoft Edge, and an internet connection (the tests visit the live OpenCart site).

```bash
java -version      # should report 21 or newer
mvn -version
```

**1. Clone**

```bash
git clone https://github.com/nhahub/NHA-5-199.git
cd NHA-5-199/Test_Project
```

**2. Fire the suite**

```bash
mvn clean test
```

**3. No window needed? Go headless**

```bash
mvn clean test -Dheadless=true
```

**4. Read the results**

After a run, open these files in a browser:

```text
target/surefire-reports/index.html
target/surefire-reports/emailable-report.html
```

> [!TIP]
> `emailable-report.html` is a compact single-page summary, handy to attach to a message or ticket.

<br/>

## 📦 Treasure Chest

|     | Deliverable                                                                            | What it is                                                      |
| --- | -------------------------------------------------------------------------------------- | --------------------------------------------------------------- |
| 📘  | [`OpenCart_Test_Plan (2).pdf`](./OpenCart_Test_Plan%20%282%29.pdf)                     | Test plan: approach and planned coverage                        |
| 📗  | [`OpenCart_Combined_Test_Report_Full.xlsx`](./OpenCart_Combined_Test_Report_Full.xlsx) | Manual workbook: stories, cases, traceability, defects, summary |
| ☕  | [`Test_Project/`](./Test_Project)                                                      | Java / Selenium / TestNG automation suite                       |
| 📝  | [`TEST-CASES-REPORT.md`](./Test_Project/TEST-CASES-REPORT.md)                          | Documentation of every automated check, by page                 |
| 🖼️  | [`OpenCart_Testing_Infographic.pptx`](./OpenCart_Testing_Infographic.pptx)             | Editable infographic source                                     |

<details>
<summary><b>🗂️ Project structure</b></summary>

<br/>

```text
NHA-5-199/
├── README.md
├── OpenCart_Test_Plan (2).pdf
├── OpenCart_Combined_Test_Report_Full.xlsx
├── OpenCart_Testing_Infographic.pptx
├── assets/                      # README banner, divider, infographic
└── Test_Project/
    ├── pom.xml
    ├── TEST-CASES-REPORT.md
    └── src/
        ├── main/
        │   └── java/org/example/
        │       ├── Main.java
        │       └── pages/       # Page Objects (11)
        └── test/
            ├── java/org/example/
            │   ├── pages/       # Page Objects (11)
            │   └── tests/       # BaseTest + 11 test classes
            └── resources/
                └── testng.xml   # Suite definition
```

`target/` is generated Maven output and is recreated every time you run the tests.

</details>

<br/>

## 🚧 Fine Print

> [!WARNING]
> Please read before drawing big conclusions from the numbers.

- The automation validates **selected public pages and UI behavior**. It is not an end-to-end test of the whole OpenCart commerce platform.
- Tests are **read-only**: no logging in, no creating accounts, no submitting contact, registration, or newsletter forms.
- External destinations are checked as links where applicable; the suite does not verify the behavior of those external sites.
- Results depend on the live OpenCart website, Microsoft Edge, and your local Java and Maven setup, so a later run may differ.
- Manual statuses and defect records reflect the recorded test cycle, not a current live-site audit.

<br/>

<img src="assets/divider.svg" alt="" width="100%"/>

<div align="center">

<br/>

### _Quality today… a more reliable tomorrow._

Built with ☕ and Java by **3EISH W JAVA TEAM** for the **Digital Egypt Pioneers Initiative**

[⭐ Repository](https://github.com/nhahub/NHA-5-199) &nbsp;·&nbsp; [🛒 OpenCart](https://www.opencart.com/) &nbsp;·&nbsp; [⬆️ Back to top](#)

<br/>

</div>
