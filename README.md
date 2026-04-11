# 🚀 SauceDemo UI Automation Framework

![Tests](https://img.shields.io/badge/Tests-7%20Passed-brightgreen)
![Framework](https://img.shields.io/badge/Framework-Selenium%20%2B%20TestNG-blue)
![Language](https://img.shields.io/badge/Language-Java-orange)

## 📌 Overview
This project is a UI automation framework built for SauceDemo using Selenium WebDriver and TestNG, following the Page Object Model (POM) design pattern. It simulates real user workflows such as login, product selection, cart navigation, and checkout, covering both positive and negative test scenarios.

---

## 🎯 Key Highlights
- Structured using Page Object Model (POM) for maintainability
- Covers end-to-end user flows (login → cart → checkout)
- Includes both positive and negative test cases
- Integrated ExtentReports for HTML reporting
- Uses WebDriverManager for automatic driver setup
- Test scenarios designed to validate both expected user behavior and failure conditions

---

## 🛠️ Tech Stack

| Tool | Purpose |
|------|---------|
| Selenium WebDriver | Browser automation |
| TestNG | Test execution & assertions |
| Java | Programming language |
| Maven | Build tool |
| ExtentReports | HTML reporting |
| WebDriverManager | Driver management |

---

## 🧱 Framework Design

The framework follows Page Object Model (POM):
- Each page has a dedicated class
- Test logic is separated from UI locators
- Improves reusability and maintainability

### Project Structure

```
src/main/java/pages      → Page classes
src/test/java/tests      → Test cases
src/test/java/listeners  → Reporting logic
reports                  → Execution reports
```

---

## ✅ Test Coverage

| # | Test Case | Type |
|---|-----------|------|
| 1 | Valid login | Positive |
| 2 | Invalid login | Negative |
| 3 | Locked user login | Negative |
| 4 | Add to cart | Positive |
| 5 | Navigate to cart | Positive |
| 6 | Complete checkout | Positive |
| 7 | Empty username validation | Negative |

---

## 📊 Test Report
- ✅ Execution Result: 7/7 Tests Passed
- 📄 Reporting Tool: ExtentReports HTML Report

---

## ⚙️ How to Run

```bash
git clone https://github.com/jegawaran3/saucedemo-selenium-testng.git
cd saucedemo-selenium-testng
mvn clean test
```

Or open in Eclipse → Run `testng.xml` as TestNG Suite

---

## 🔮 Future Enhancements
- Data-driven testing (Excel/JSON)
- Parallel test execution
- Cross-browser testing
- CI/CD integration (GitHub Actions)

---

## 👤 Author
**Jegadeeshwaran Madhiyazagan**  
Junior QA Automation Engineer | Singapore  
📧 jegawaran333@gmail.com  
🔗 linkedin.com/in/jegadeeshwaran-madhiyazagan-847724401  
🐙 github.com/jegawaran3