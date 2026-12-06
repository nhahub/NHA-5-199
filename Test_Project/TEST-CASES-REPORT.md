# OpenCart Page Test Report

**Target pages:**

- Home: https://www.opencart.com/index.php?route=common/home
- Features: https://www.opencart.com/index.php?route=cms/feature
- Demo: https://www.opencart.com/index.php?route=cms/demo
- Marketplace: https://www.opencart.com/index.php?route=marketplace/extension
- Account registration: https://www.opencart.com/index.php?route=account/register
- Account login: https://www.opencart.com/index.php?route=account/login
- Showcase: https://www.opencart.com/index.php?route=cms/showcase
- Contact: https://www.opencart.com/index.php?route=support/contact
- Partner directory: https://www.opencart.com/index.php?route=support/partner
- OpenCart Blog: https://www.opencart.com/blog
- Downloads: https://www.opencart.com/index.php?route=cms/download

**Technology:** Java 21, Selenium WebDriver, Microsoft Edge, TestNG, and the Page Object Model (POM).  
**Scope:** Read-only page tests, including local tab navigation on the Features page. The tests do not log in, submit data, or follow external links.

## Test Design and Wait Strategy

- **Page Objects:** `HomePage`, `FeaturePage`, `DemoPage`, `MarketplacePage`, `RegisterPage`, `LoginPage`, `ShowcasePage`, `ContactPage`, `PartnerPage`, `BlogPage`, and `DownloadPage` are located under `src/main/java/org/example/pages`. They contain page locators and methods for reading page state or interacting with tabs. Assertions are kept in the corresponding test classes under `src/test/java/org/example/tests`.
- **Browser management:** `BaseTest` starts one Microsoft Edge instance per test class and closes it after the tests. Both headed and headless modes are supported.
- **Wait strategy:** Selenium `WebDriverWait` waits up to 20 seconds for page content and tab changes after interaction. The suite does not use fixed sleeps or implicit waits.
- **TestNG groups:** `critical`, `happy`, and `regression`. `src/test/resources/testng.xml` runs tests for all eleven pages.

## Home Page Test Cases

| ID | Type | Test Case | What It Checks |
|---|---|---|---|
| HOME-CRIT-01 | Critical | Home page loads | Verifies the page title, route, and visible content. |
| HOME-CRIT-02 | Critical | Download and demo links | Verifies that the download and demo links appear in the hero section and point to the expected destinations. |
| HOME-HAPPY-01 | Happy | Hero content | Verifies the main heading and platform description. |
| HOME-HAPPY-02 | Happy | OpenCart features | Verifies the features section heading and the four feature titles. |
| HOME-REG-01 | Regression | Navigation links | Verifies the destinations of the Features, Demo, Marketplace, Blog, and Download links. |
| HOME-REG-02 | Regression | Cloud and Marketplace sections | Verifies that both sections appear, along with the Marketplace heading and link. |
| HOME-REG-03 | Regression | Achievements section | Verifies the section heading and the five award images. |

## Features Page Test Cases

| ID | Type | Test Case | What It Checks |
|---|---|---|---|
| FEATURE-CRIT-01 | Critical | Features page loads | Verifies the title, route, and `OpenCart Features` heading. |
| FEATURE-CRIT-02 | Critical | Feature categories are available | Verifies that all seven tabs and their in-page links are present. |
| FEATURE-HAPPY-01 | Happy | Page introduction and default tab | Verifies the introduction, the Admin tab, and its main content on initial load. |
| FEATURE-HAPPY-02 | Happy | Administration features | Verifies features related to the administration panel, users, stores, products, offers, and backups. |
| FEATURE-REG-01 | Regression | Tab navigation | Opens the Unlimited everything and Customer tabs, returns to Admin, and checks their content. Also verifies the Download Now link. |
| FEATURE-REG-02 | Regression | Main navigation links | Verifies that Features, Marketplace, and Download links still point to the correct pages. |

## Demo Page Test Cases

| ID | Type | Test Case | What It Checks |
|---|---|---|---|
| DEMO-CRIT-01 | Critical | Demo page loads | Verifies the page title, route, and `OpenCart Demonstration` heading. |
| DEMO-CRIT-02 | Critical | Store and administration demo destinations | Verifies that the Store Front and Administration links use HTTPS, point to the expected destinations, and open in a new tab. |
| DEMO-HAPPY-01 | Happy | Demo description and cards | Verifies the introduction and the Store Front and Administration cards in order. |
| DEMO-HAPPY-02 | Happy | Administration demo access notice | Verifies that the administration card displays the public demo access information without logging in. |
| DEMO-REG-01 | Regression | Documentation link | Verifies that the Official Documentation link points to the official documentation and opens in a new tab. |
| DEMO-REG-02 | Regression | Navigation links | Verifies that Demo and Features still point to their correct destinations. |

## Marketplace Test Cases

| ID | Type | Test Case | What It Checks |
|---|---|---|---|
| MARKET-CRIT-01 | Critical | Marketplace page loads | Verifies the page title, route, and main marketplace heading. |
| MARKET-CRIT-02 | Critical | Search and categories | Verifies that the search field and button are visible and that the main marketplace categories are available. |
| MARKET-HAPPY-01 | Happy | Marketplace introduction | Verifies that the introduction describes more than 13,000 extensions and that the All category is available. |
| MARKET-HAPPY-02 | Happy | Extension cards | Verifies that extensions are displayed and that each card has a title, price, and details link. |
| MARKET-REG-01 | Regression | License filters | Verifies that the All, Commercial, and Free options are available. |
| MARKET-REG-02 | Regression | Version and sorting filters | Verifies that OpenCart 4.1.0.4 and all five sorting options are available. |
| MARKET-REG-03 | Regression | Site navigation links | Verifies that Marketplace and Features still point to the correct pages. |

## Registration Page Test Cases

| ID | Type | Test Case | What It Checks |
|---|---|---|---|
| REGISTER-CRIT-01 | Critical | Registration page loads | Verifies the page title, route, and form heading. |
| REGISTER-CRIT-02 | Critical | Required fields | Verifies the username, first name, last name, email, country, and password fields, including their labels and required indicators. |
| REGISTER-HAPPY-01 | Happy | Country options | Verifies that a broad list of countries is available, including Egypt and the United States. |
| REGISTER-HAPPY-02 | Happy | Registration action is available | Verifies that the Register button is visible and the form is configured to submit using POST, without clicking the button or submitting the form. |
| REGISTER-REG-01 | Regression | Registration benefits and navigation | Verifies the Marketplace link among the account benefits and the Register and Login navigation links. |

## Login Page Test Cases

| ID | Type | Test Case | What It Checks |
|---|---|---|---|
| LOGIN-CRIT-01 | Critical | Login page loads | Verifies the page title, route, and main heading. |
| LOGIN-CRIT-02 | Critical | Email and password fields | Verifies that both fields and their labels are visible and use the appropriate input types, without entering credentials. |
| LOGIN-HAPPY-01 | Happy | Login action is available | Verifies that the Login button is present and the form is configured to submit using POST, without clicking the button or submitting data. |
| LOGIN-REG-01 | Regression | Password recovery and account registration | Verifies the destinations of the forgotten-password and account-registration links. |
| LOGIN-REG-02 | Regression | Navigation links | Verifies that Login and Register remain in the navigation and point to their expected destinations. |

## Showcase Page Test Cases

| ID | Type | Test Case | What It Checks |
|---|---|---|---|
| SHOWCASE-CRIT-01 | Critical | Showcase page loads | Verifies the page title, route, and OpenCart success stories heading. |
| SHOWCASE-CRIT-02 | Critical | Success stories and store gallery | Verifies that stories, matching carousel indicators, and store cards are present. |
| SHOWCASE-HAPPY-01 | Happy | Success story content | Verifies the rapid-growth description, a testimonial, and a Visit Website link in the active story. |
| SHOWCASE-HAPPY-02 | Happy | Store card details | Verifies that each store card has a name, image, and HTTP(S) project link configured to open in a separate tab. |
| SHOWCASE-REG-01 | Regression | Showcase categories | Verifies that the eight store categories and the All Stores link remain available. |
| SHOWCASE-REG-02 | Regression | Navigation links | Verifies that Showcase and Marketplace remain in the navigation and point to their expected destinations. |

## Contact Page Test Cases

| ID | Type | Test Case | What It Checks |
|---|---|---|---|
| CONTACT-CRIT-01 | Critical | Contact page loads | Verifies the page title, route, and `Contact Us` heading. |
| CONTACT-CRIT-02 | Critical | Contact request fields | Verifies that the reason, name, email, and message fields and their labels are present, and that Send Message is available as a button. The form is not submitted. |
| CONTACT-HAPPY-01 | Happy | Contact reason options | Verifies the introductory text and all six contact reasons. The test does not change the selection to avoid triggering AJAX. |
| CONTACT-HAPPY-02 | Happy | Support email and office information | Verifies that the support email is a `mailto` link and that the office address and business hours are displayed. |
| CONTACT-REG-01 | Regression | Support and navigation links | Verifies the destinations of the customer and extension support links and the Contact Us and Showcase navigation links. |

## Partner Directory Test Cases

| ID | Type | Test Case | What It Checks |
|---|---|---|---|
| PARTNER-CRIT-01 | Critical | Partner directory loads | Verifies the page title, route, and directory heading. |
| PARTNER-CRIT-02 | Critical | Partner cards | Verifies that partners are displayed and each card has a name, country, and View Partner link. |
| PARTNER-HAPPY-01 | Happy | Partner program description | Verifies the description of partner services and the All option in the country filter. |
| PARTNER-HAPPY-02 | Happy | Partnership application link | Verifies that Apply Now is visible and points to the partnership application page. |
| PARTNER-REG-01 | Regression | Directory filters | Verifies that country, partner type, and approval status options are available. |
| PARTNER-REG-02 | Regression | Pagination and navigation | Verifies the next-page link and the OpenCart Partners and Contact Us links. |

## OpenCart Blog Test Cases

| ID | Type | Test Case | What It Checks |
|---|---|---|---|
| BLOG-CRIT-01 | Critical | Blog page loads | Verifies the page title, route, and main heading. |
| BLOG-CRIT-02 | Critical | Article cards | Verifies that articles appear and each card has a title, excerpt, and Continue Reading link. |
| BLOG-HAPPY-01 | Happy | Introduction and categories | Verifies the introduction text and all six article categories. |
| BLOG-HAPPY-02 | Happy | Search, newsletter, and trending articles | Verifies that the search controls, newsletter section, and a trending article link are displayed. |
| BLOG-REG-01 | Regression | Article pagination | Verifies that a link to the second page is available. |
| BLOG-REG-02 | Regression | Navigation links | Verifies that Blog and Marketplace remain in the navigation and point to their expected destinations. |

## Downloads Page Test Cases

| ID | Type | Test Case | What It Checks |
|---|---|---|---|
| DOWNLOAD-CRIT-01 | Critical | Downloads page loads | Verifies the page title, route, and heading for the version download section. |
| DOWNLOAD-CRIT-02 | Critical | Latest release download link | Verifies that the OpenCart download link points to the official download endpoint. The test does not click the link or start a download. |
| DOWNLOAD-HAPPY-01 | Happy | Version and release notes | Verifies that a correctly formatted version number and links to release notes and previous releases are displayed. |
| DOWNLOAD-HAPPY-02 | Happy | Installation guide | Verifies the three installation steps and the presence of a tutorial video. |
| DOWNLOAD-REG-01 | Regression | Suggested extensions | Verifies that extensions related to the download page are listed. |
| DOWNLOAD-REG-02 | Regression | Navigation links | Verifies the Download and Marketplace destinations in the main navigation. |

## Running Tests and Reports

From the project directory:

```powershell
mvn test
```

Run Microsoft Edge in headless mode:

```powershell
mvn test -Dheadless=true
```

Surefire results and TestNG reports are written to `target/surefire-reports`. Tests require Microsoft Edge and an active connection to the public site; site outages or access restrictions may affect execution.

**Latest verification:** `mvn clean test -Dheadless=true` — all 65 tests across eleven pages passed, with zero failures, errors, or skipped tests.
