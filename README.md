# MakeMyTrip Automation Suite (Selenium + Cucumber + JUnit)

This repository contains a small BDD automation framework for testing the MakeMyTrip website using Selenium WebDriver, Cucumber (feature files), and JUnit. It is intended as a lightweight example test suite with Page Object pattern, a WebDriver factory, and reporting via Extent/Cucumber adapters.

---

## Highlights

- Java 17, Maven build
- Selenium 4 for browser automation
- Cucumber 7 for BDD-style feature files
- JUnit 4 runner to execute feature suites
- Thread-safe WebDriver factory for parallel-friendly runs
- Extent/Cucumber adapter for HTML reporting

---

## Prerequisites

- Java 17 installed and JAVA_HOME set
- Maven (3.6+) installed and on PATH
- Chrome or Edge browser installed
- Compatible WebDriver binaries available on PATH (chromedriver/msedgedriver). Recommended approach is to use WebDriverManager or keep drivers in PATH.

---

## Quick setup

1. Clone the repository.
2. Configure test settings in `src/test/resources/config.properties` (see configuration section below).
3. Run tests with Maven:

```powershell
mvn test
```

By default, the suite uses Chrome. To change the browser, update `browser` in `config.properties` (supported: `chrome`, `edge`).

---

## Configuration

The test runner reads `src/test/resources/config.properties`. Key properties:

- baseUrl - the target application URL (default: https://www.makemytrip.com/)
- browser - browser to run tests in (`chrome` or `edge`)
- implicitWait - implicit wait timeout (seconds)
- explicitWait - explicit wait timeout (seconds)

Example (`src/test/resources/config.properties`):

```
baseUrl=https://www.makemytrip.com/
browser=chrome
implicitWait=10
explicitWait=10
```

Notes:
- The framework's `WebDriverFactory` reads `browser` and configures browser-specific options.
- If you prefer automatic driver management, consider adding WebDriverManager to the POM and updating `WebDriverFactory` to use it.

---

## Project structure (important files)

- `pom.xml` - Maven configuration and dependencies
- `src/test/resources/features/` - Cucumber feature files
- `src/test/java/stepDefinitions/` - Cucumber step definitions
- `src/test/java/pageObjects/` - Page Object classes
- `src/test/java/factory/WebDriverFactory.java` - Thread-local WebDriver lifecycle
- `src/test/java/utils/ConfigReader.java` - Simple properties reader
- `src/test/java/runners/TestRunner.java` - Cucumber/JUnit runner
- `src/test/resources/extent.properties` - extent report config (adapter)

Use the feature files in `src/test/resources/features/` as the canonical place to add new scenarios.

---

## Running tests & reports

- Run the full test suite:

```powershell
mvn test
```

- Generated reports are written to `target/cucumber-report/` and the extent adapter output location (see `extent.properties`). Open `target/cucumber-report/all.html` (or the generated Extent HTML) to view results.

---

## Troubleshooting

- WebDriver / Browser compatibility errors:
  - Ensure the driver binary version matches the installed browser version.
  - Add the driver binary to your PATH or enable WebDriverManager.

- Failing to load `config.properties`:
  - `ConfigReader` loads `config.properties` from the test classpath. Ensure `src/test/resources` is on the classpath and the file exists.

- Tests flaky due to timing:
  - Prefer explicit waits in Page Objects using WebDriverWait and expected conditions rather than relying solely on implicit waits.

---

## Extending the project

- Add new Page Objects under `pageObjects/` and reference them from step definitions.
- Add feature files to `src/test/resources/features/` and bind steps in `stepDefinitions/`.
- Consider adding WebDriverManager (io.github.bonigarcia:webdrivermanager) to automatically manage driver binaries.
- For parallel execution, enable Cucumber/ Surefire parallel options and ensure page objects and tests are thread-safe.

---

## CI recommendations

- Use a matrix job to run tests against multiple browsers/OS combinations.
- Cache Maven repository between runs to speed up builds.
- Use headless mode for CI builds (update `WebDriverFactory` to accept a `headless` flag or profile).

---

## License & Contribution

This repository is provided as-is for demonstration purposes. Feel free to open issues or contribute improvements.

---

If you'd like, I can also:
- Add a CONTRIBUTING.md with contributor guidelines
- Wire in WebDriverManager to avoid manual driver binaries
- Add a sample GitHub Actions CI workflow to run tests on push
