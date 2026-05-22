# E-Commerce Shopping Cart Automation Project 🛒

Welcome to the **E-Commerce Shopping Cart Automation Project**! This project is a comprehensive showcase of modern QA automation architecture using **plain Java and Selenium WebDriver**. It demonstrates advanced testing methodologies, custom reporting, and a robust automation framework—all without relying on heavy third-party runners like TestNG or JUnit.

## 🚀 Key Features

* **Page Object Model (POM) Architecture:** The framework strictly adheres to POM design principles, cleanly separating UI elements and interactions from the actual test logic for maximum maintainability.
* **Data-Driven Testing (DDT):** Login scenarios are dynamically executed by parsing user credentials and expected outcomes directly from a `testdata.csv` file.
* **Cross-Browser & Cross-Environment Support:** A custom test runner (`RunCrossBrowserTests.java`) loops through various environments (`chrome`, `edge`, `firefox`) and supports dynamic toggling of `Headless` mode via a centralized configuration properties file.
* **Custom HTML Reporting with Screenshots:** Upon execution, the framework generates a beautiful, categorized `test-report.html`. This report dynamically injects screenshots of failures (or successes) and categorizes every scenario by its **Browser** and **Testing Type**.
* **Comprehensive Testing Methodologies:** The suite explicitly maps tests into industry-standard categories:
  * *Data-Driven Testing* (Login)
  * *Functional Testing* (Search, Cart Logic)
  * *UI Automation* (Checkout Flow)
  * *Regression Testing* (E2E Payment Processing)
* **Mocked Integration:** Simulates Email Notifications and third-party integrations to demonstrate architectural readiness for SMTP/API hooking.

## 📁 Project Structure

```
├── Frontend/                 # The locally hosted E-Commerce web application (HTML/CSS/JS)
├── SeleniumScripts/          # The core Automation Framework
│   ├── BrowserSetup.java     # Centralized WebDriver management and Screenshot utilities
│   ├── HtmlReporter.java     # Custom HTML Report generation engine
│   ├── config.properties     # Externalized configuration (browser, headless mode)
│   ├── testdata.csv          # DDT input data
│   ├── RunAllTests.java      # Standard suite executor
│   ├── RunCrossBrowserTests.java # Cross-Browser suite executor
│   ├── *Page.java            # Page Object Model classes
│   └── *Test.java            # Actual Test logic
└── Screenshots/              # Automatically generated test evidence
```

## 🛠️ Technology Stack
* **Language:** Java
* **Automation Tool:** Selenium WebDriver (v4.20.0 with native Selenium Manager)
* **Application Under Test:** Local E-Commerce SPA built with HTML5, CSS3, and Vanilla JavaScript
* **Reporting:** Custom Java StringBuilder mapped to HTML/CSS injection

## ⚙️ How to Run

1. **Start the Application:**
   Start a local server in the project root directory targeting the `Frontend/` folder.
   ```bash
   python -m http.server 8080 -d Frontend
   ```

2. **Compile the Framework:**
   Ensure you have the Selenium server jar in your classpath.
   ```bash
   javac -cp "selenium-server-4.20.0.jar;." SeleniumScripts/*.java
   ```

3. **Execute the Suite:**
   Run the Cross-Browser test suite which loops through configured browsers.
   ```bash
   java -cp "selenium-server-4.20.0.jar;." SeleniumScripts.RunCrossBrowserTests
   ```

4. **View the Report:**
   Once finished, open `test-report.html` in any browser to review the categorized results and screenshot evidence!

## 👩‍💻 Author
**Meghana Nadar**  
*Email:* meghananadar878@gmail.com  
*GitHub:* [@meghananadar](https://github.com/meghananadar)
