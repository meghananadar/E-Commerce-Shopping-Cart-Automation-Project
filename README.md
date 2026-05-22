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

## 🧪 Detailed Test Cases Executed

The suite automates 19 distinct test cases spanning across 5 core modules of the application. When run in cross-browser mode, these yield 38+ total test executions.

### 1. Login Module (Data-Driven Testing)
* **Valid Login:** Verifies successful login with correct admin credentials.
* **Invalid Login:** Verifies error handling for wrong username/password combinations.
* **SQL Injection Test:** Verifies the login form securely rejects malicious input (e.g., `' OR '1'='1`).
* **Empty Credentials:** Verifies form validation when submitting completely blank fields.

### 2. Search Module (Functional Testing)
* **Search Existing Product:** Validates that searching for an existing product (e.g., "Headphones") returns correct results.
* **Search Unavailable Product:** Validates that searching for a non-existent item returns the "No products found" message.
* **Empty Search Field:** Validates that submitting an empty search query returns all default products.
* **Filter by Category:** Validates the category dropdown effectively filters the DOM elements (e.g., "Electronics").

### 3. Cart Module (Functional Testing)
* **Add to Cart:** Validates that clicking "Add to Cart" successfully stages the item in the Cart page.
* **Increase Quantity:** Verifies that adding the same item multiple times increments the quantity counter correctly.
* **Remove Product:** Validates the "Remove" button clears the item and triggers the "Your cart is empty" state.
* **Verify Total Price Calculation:** Injects mocked cart items via LocalStorage and verifies that the `Total Price` mathematically computes correctly.

### 4. Checkout Module (UI Automation)
* **Empty Address Field:** Verifies the checkout form blocks submission if the shipping address is missing.
* **Invalid Phone Number:** Validates regex parsing by rejecting phone numbers that do not meet the 10-digit requirement.
* **Successful Navigation:** Verifies that entering valid checkout details successfully routes the user to the Payment gateway.

### 5. Payment Module (Regression / E2E Testing)
* **Empty Payment Fields:** Ensures the payment form cannot be submitted blank.
* **Invalid Card Number:** Verifies Luhn-algorithm or basic length validation rejects invalid card sequences.
* **Valid Order Placement:** Submits a fully valid E2E payment payload and verifies the system routes to the "Order Successful!" confirmation page.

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

