# Hybrid Automation Testing Framework (UI + API)

Welcome to the **Hybrid E-Commerce Automation Framework**. This project is a production-ready template built using Java, Selenium WebDriver, Rest Assured, and TestNG.

It is designed to serve as a comprehensive example of modern, scalable automation architecture, perfect for testing applications like SauceDemo (UI) and FakeStoreAPI (API).

---

## 🛠 Tech Stack

- **Language**: Java (JDK 21)
- **UI Automation**: Selenium WebDriver 4
- **API Automation**: Rest Assured 5
- **Test Runner**: TestNG
- **Build Tool**: Maven
- **Design Pattern**: Page Object Model (POM)
- **Reporting**: Extent Reports 5
- **Logging**: Log4j2
- **Data-Driven**: Apache POI (Excel)

---

## 📂 Project Architecture

A clean, industry-standard folder structure is critical for maintainability.

```
src/
├── main/
│   ├── java/com/ecommerce/utils/    # Reusable Utilities
│   │   ├── ConfigReader.java        # Reads properties files
│   │   ├── ExcelUtils.java          # Handles Excel parsing for Data-Driven tests
│   │   ├── WaitUtils.java           # Explicit Waits helper
│   │   ├── ScreenshotUtils.java     # Captures UI screenshots on failure
│   │   └── ExtentReportManager.java # HTML report configuration
│   └── resources/
│       ├── config.properties        # Environment & Execution configs
│       └── log4j2.xml               # Logging configuration
├── test/
│   ├── java/com/ecommerce/
│   │   ├── base/                    # Base architecture
│   │   │   └── BaseTest.java        # ThreadLocal WebDriver Setup/Teardown
│   │   ├── pages/                   # Page Object Model classes
│   │   │   ├── LoginPage.java
│   │   │   ├── ProductsPage.java
│   │   │   ├── CartPage.java
│   │   │   └── CheckoutPage.java
│   │   ├── api/                     # API Architecture
│   │   │   └── ApiClient.java       # Rest Assured wrapper
│   │   ├── tests/                   # Actual Test Cases
│   │   │   ├── ui/                  # UI Tests (Login, Cart, Checkout)
│   │   │   └── api/                 # API Tests (GET, POST endpoints)
│   │   └── listeners/               # TestNG Listeners
│   │       ├── TestListener.java    # Handles Reports & Screenshots
│   │       ├── RetryAnalyzer.java   # Retries flaky tests
│   │       └── AnnotationTransformer.java # Injects RetryAnalyzer
│   └── resources/
│       └── testdata/                # Excel files for Data-Driven tests
│           └── TestData.xlsx
```

---

## 🚀 Beginner's Guide: How It Works (ELI5)

Think of this framework like a well-organized kitchen:

1. **`pom.xml` (The Recipe Book)**: Tells Maven exactly what ingredients (libraries like Selenium, TestNG) to download before we can start cooking (testing).
2. **`BaseTest` (The Stove)**: Turns on the stove (Browser) before every recipe and turns it off after. We use `ThreadLocal` which is like giving every chef their own stove so they don't bump into each other when cooking at the same time (Parallel Execution).
3. **`Pages` (The Ingredients & Utensils)**: In `LoginPage.java`, we define *where* the username box is and *how* to type in it. Tests just say "login", the Page handles the "how". This is the **Page Object Model**.
4. **`Tests` (The Chefs)**: In `LoginTest.java`, the chef says "Go to LoginPage, and perform login". If it works, the chef says "Pass!".
5. **`Utils` (The Helpers)**: Need to chop vegetables fast? The `WaitUtils` or `ExcelUtils` are little robot helpers that do specific chores for the chefs.
6. **`Listeners` (The Health Inspector)**: `TestListener` watches the chefs. If a chef drops a plate (test fails), the listener immediately snaps a photo (`ScreenshotUtils`) and writes it in the final report (`ExtentReportManager`).

---

## ⚙️ How to Run the Tests

### From Command Line (Maven)
Make sure you have Java and Maven installed. Open your terminal in the project root:

```bash
# Run all tests using the configurations in testng.xml
mvn clean test
```

### From IDE (IntelliJ / Eclipse)
1. Right-click on `testng.xml`
2. Select **Run 'testng.xml'**

---

## 📊 Extent HTML Reports
After execution, a beautiful, interactive HTML report is generated in the `reports/` folder.
- Open `reports/Test-Report-YYYY.MM.DD.HH.MM.SS.html` in any web browser.
- It includes Pass/Fail pie charts, execution times, and **attached screenshots** for any failed UI tests!

---

## 🔄 Jenkins Pipeline Integration

This framework is CI/CD ready. To run this in Jenkins, create a **Pipeline Job** and use the following `Jenkinsfile` structure:

```groovy
pipeline {
    agent any

    tools {
        // Ensure you have configured 'Maven 3' and 'JDK 21' in Jenkins Global Tool Configuration
        maven 'Maven 3'
        jdk 'JDK 21'
    }

    stages {
        stage('Checkout') {
            steps {
                git 'https://github.com/your-username/your-repo.git'
            }
        }

        stage('Clean and Test') {
            steps {
                // Runs our automation suite
                sh 'mvn clean test'
            }
        }
    }

    post {
        always {
            // Publish TestNG Results
            junit 'target/surefire-reports/testng-results.xml'

            // Archive Extent HTML Reports
            archiveArtifacts artifacts: 'reports/*.html', allowEmptyArchive: true
            archiveArtifacts artifacts: 'screenshots/*.png', allowEmptyArchive: true
        }
    }
}
```

---

## 🌟 Best Practices Implemented

1. **ThreadLocal WebDriver**: Centralized management to support parallel execution without session collisions.
2. **Page Object Model (POM)**: Separation of UI Locators and Actions from Test logic. Increases reusability.
3. **Data-Driven Testing (DDT)**: Externalizing test data into Excel via TestNG `@DataProvider`.
4. **API Abstraction**: Using a wrapper (`ApiClient`) for Rest Assured ensures tests are clean and only contain assertions.
5. **Automatic Retries**: Implemented `IRetryAnalyzer` to handle flaky tests caused by temporary network glitches.
6. **Robust Synchronization**: Replaced brittle `Thread.sleep()` with Selenium Explicit Waits (`WaitUtils`).
7. **Clean Logging**: Configured `Log4j2` for detailed debugging info without cluttering the console.
