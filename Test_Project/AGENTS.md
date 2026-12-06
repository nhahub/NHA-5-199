# AGENTS.md

## Project Overview

- Small Maven-based Java project with artifact `org.example:Test_Project:1.0-SNAPSHOT`.
- The application entry point is `org.example.Main` in `src/main/java/org/example/Main.java`.
- Selenium Java `4.54.0` and TestNG `7.11.0` are declared in `pom.xml`.
- The project is currently a Selenium scaffold: `Main.main(...)` is empty, although `Main.java` imports `By`, `WebDriver`, and `EdgeDriver`.

## Repository Layout

- `pom.xml` — Maven coordinates, Java release settings, and dependencies.
- `src/main/java/org/example/Main.java` — application entry point and package for new Java classes.
- `src/main/resources/` — currently empty; place runtime resources here.
- `src/test/java/org/example/pages/` — Selenium page objects.
- `src/test/java/org/example/tests/` — TestNG Selenium tests and shared browser setup.
- `src/test/resources/testng.xml` — TestNG suite definition.
- `target/` — generated Maven output; do not edit or commit generated files.

## Build and Run

- From the project root, compile and run tests with:
  - `mvn test`
  - `mvn clean test`
  - `mvn test -Dheadless=true` for headless Microsoft Edge
- Run the application entry point with:
  - `mvn exec:java -Dexec.mainClass=org.example.Main`
  (`exec-maven-plugin` is not currently declared, so prefer IDE execution or add the plugin if command-line execution is required.)
- `pom.xml` sets both `maven.compiler.source` and `maven.compiler.target` to `21`; a JDK 21 or newer installation is required.
- There is no Maven wrapper (`mvnw`/`mvnw.cmd`), and `.mvn/` is empty, so use the system Maven installation.

## Testing

- Tests use TestNG and Selenium `4.54.0`; run them with `mvn test`.
- The OpenCart demo page suite starts and quits Microsoft Edge through `EdgeDriver`; pass `-Dheadless=true` or set `OPENCART_HEADLESS=true` for CI-style runs.
- The demo page tests are read-only: they verify page content and demo links without logging in or submitting data.
- TestNG/Surefire results are written under `target/surefire-reports`.

## Selenium Conventions

- Keep Selenium-based code under `org.example` unless the project grows enough to justify a new package.
- Selenium tests use Microsoft Edge via `org.openqa.selenium.edge.EdgeDriver`.
- Preserve Selenium WebDriver lifecycle management: close or quit browser instances rather than leaving them running.
- Keep page locators and page interactions in Page Object classes; keep assertions in TestNG test classes.
- Do not store real account passwords in source files or `pom.xml`; supply credentials only through environment variables or Maven system properties.

## Change Guidelines

- Keep Java source in `src/main/java` and match the existing package: `org.example`.
- Use UTF-8 as configured in `pom.xml`.
- Add new runtime dependencies to `pom.xml` rather than storing JARs in source directories.
- If adding Selenium automation, define browser setup and element interactions explicitly in classes under `src/main/java/org/example` and keep `Main.main(...)` as the application entry point unless the architecture is intentionally expanded.