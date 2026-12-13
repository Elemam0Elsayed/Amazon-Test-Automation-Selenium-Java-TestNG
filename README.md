# Amazon Test Automation Framework
 
UI test automation framework for **Amazon Egypt** (`amazon.eg`), built with **Selenium WebDriver**, **Java 21**, and **TestNG**, with interactive **Allure** reports and a GitHub Actions pipeline.
 
> ⚠️ This project is for learning and portfolio purposes only. It is not intended for scraping, bulk automation, or automated purchasing, which violate Amazon's Terms of Use.
 
## Tech Stack
 
| Tool | Purpose |
|------|---------|
| Java 21 | Programming language |
| Selenium WebDriver 4.41 | Browser automation (driver managed by Selenium Manager) |
| TestNG 7.12 | Test runner and assertions |
| Maven | Build and dependency management |
| Allure Report 2.34 | Interactive test reporting |
| AspectJ | Enables Allure step tracking |
| JSON Path / JSON Simple | Reading test data from JSON |
| Commons IO | File utilities (screenshots, report cleanup) |
| GitHub Actions | CI pipeline |
 
## Test Coverage
 
About 46 test cases across three features:
 
| Feature | Class               | Tests | What is covered |
|---------|---------------------|-------|-----------------|
| Registration | `feature.TestReg`   | 12 | Empty / invalid email and mobile number, existing account, empty name, empty and invalid mobile on step 2, empty and short password, empty and mismatched confirm password, valid new email |
| Login | `feature.TestLogin` | 16 | Empty / invalid email and phone (short, long), unregistered email, empty and wrong password, Conditions of Use and Privacy Notice links, forgot password, email with spaces, case sensitivity, successful login, logout |
| Cart | `feature.TestCart`  | 18 | Empty cart, add item, product image, increase / decrease quantity, delete (icon and link), max quantity, quantity limits and invalid input, select / deselect all, save for later, move back to cart, delete from saved items, cart total, open product page from cart |
 
## Project Structure
 
```
.
├── .github/workflows/          # CI pipeline (E2E Pipeline.yml)
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── drivers/        # Browser enum + Chrome / Edge / Firefox / Safari factories, ThreadLocal WebDriverFactory
│   │   │   ├── Listeners/      # TestNGListeners (logging, screenshots, Allure setup)
│   │   │   └── util/           # allureUtils, screenShotUtils, excelReader, jsonReader, ReadProrerties
│   │   └── resources/          # allure.properties, config.properties, test data, listener registration
│   └── test/java/
│       ├── feature/            # TestReg, TestLogin, TestCart
│       ├── page/           # RegPage, LoginPage, CartPage
│       └── test_data/          # JSON test data
├── Run.xml                     # TestNG suite
├── pom.xml
└── README.md

## Author
 
Elemam Elsayed
 
