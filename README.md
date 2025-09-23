# Amazon Video Games Test Automation

This project automates an end-to-end e-commerce scenario on Amazon Egypt using Selenium WebDriver with Java 21 and TestNG framework.

## 📋 Test Scenario

The automation performs the following steps:
1. **Login**: Open Amazon Egypt and authenticate user
2. **Navigation**: Access "All" menu → Video Games → All Video Games
3. **Filtering**: Apply filters for "Free Shipping" and "New" condition
4. **Sorting**: Sort products by price (High to Low)
5. **Shopping**: Add all products under 15,000 EGP to cart (navigate pages if needed)
6. **Verification**: Confirm all products are added to cart
7. **Checkout**: Add shipping address and select Cash on Delivery
8. **Validation**: Verify total amount including shipping fees

## 🏗️ Project Structure

```
src/
├── main/
│   └── java/
│       ├── Pages/                          # Page Object Model Classes
│       │   ├── CheckOutPage.java          # Checkout process page
│       │   ├── CreatingAddressPage.java   # Address creation page
│       │   ├── FilterPage.java            # Product filtering page
│       │   ├── HomePage.java              # Amazon homepage
│       │   ├── LoginPage.java             # Login functionality
│       │   ├── SaveAddedProducts.java     # Cart management
│       │   └── VideoGamesPage.java        # Video games section
│       └── utilities/
│           ├── commonHelper/              # Common helper utilities
│           │   ├── AssertionHelper.java   # Custom assertions
│           │   └── ElementHelper.java     # WebElement utilities
│           ├── config/
│           │   └── LoadProperties.java    # Configuration loader
│           ├── datareaders/               # Data handling utilities
│           │   ├── DataProviderUtils.java # TestNG data providers
│           │   └── JSONReaderUtil.java    # JSON file reader
│           ├── driverManager/
│           │   └── DriverManager.java     # WebDriver management
│           └── extentReport/              # Reporting utilities
│               ├── ExtentReportListener.java
│               └── ExtentReportManager.java
│
test/
├── java/
│   ├── AddVideoGamesProductsTo...java     # Main test class
│   ├── BaseTest.java                      # Test base configuration
│   ├── CheckoutTest.java                  # Checkout process tests
│   └── LoginTest.java                     # Login functionality tests
└── resources/
    └── environmentSetup.properties        # Environment configuration

Additional Files:
├── .gitignore                            # Git ignore rules
├── pom.xml                               # Maven dependencies
└── xmlRunners/                           # TestNG suite configurations
```

## 🛠️ Prerequisites

- **Java 21** (JDK 21 or higher)
- **Maven 3.6+** 
- **Chrome Browser** (latest version recommended)
- **Internet Connection** for downloading dependencies
- **Amazon Egypt Account** with valid credentials

## 📦 Dependencies

The project uses the following main dependencies (managed via Maven):

- **Selenium WebDriver** - Web automation framework
- **TestNG** - Testing framework
- **WebDriverManager** - Automatic driver management
- **ExtentReports** - HTML reporting
- **Jackson** - JSON processing
- **Apache Commons** - Utility libraries

## 🚀 Installation & Setup

### 1. Clone the Repository
```bash
git clone <repository-url>
cd amazon-video-games-automation
```

### 2. Install Java 21
Ensure Java 21 is installed and set as JAVA_HOME:
```bash
java -version  # Should show Java 21
```

### 3. Install Maven Dependencies
```bash
mvn clean install
```

### 4. Configure Test Data
Update `test/resources/environmentSetup.properties` with your credentials:

## ▶️ Running the Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=AddVideoGamesProductsToCartTest
```

### Run with TestNG XML
```bash
mvn test -DsuiteXmlFile=xmlRunners/testng.xml
```

### Run with Custom Browser
```bash
mvn test -Dbrowser=firefox
```

## 📊 Test Reports

After test execution, reports are generated in:
- **ExtentReports**: `target/extent-reports/`
- **TestNG Reports**: `target/surefire-reports/`
- **Screenshots**: `target/screenshots/` (for failed tests)

## 🔧 Configuration Options

### Browser Configuration
Supported browsers: `chrome`, `firefox`, `edge`

### Environment Properties
- `implicit.wait`: Default wait time for elements
- `explicit.wait`: Maximum wait time for specific conditions
- `screenshot.on.failure`: Enable/disable failure screenshots

## 🧪 Test Classes Overview

| Class | Purpose |
|-------|---------|
| `BaseTest.java` | Base configuration, driver setup/teardown |
| `LoginTest.java` | User authentication tests |
| `AddVideoGamesProductsToCartTest.java` | Main workflow |
| `CheckoutTest.java` | Checkout process |

## 📁 Page Object Classes

| Page Class | Functionality |
|------------|---------------|
| `HomePage.java` | Amazon homepage navigation |
| `LoginPage.java` | User login operations |
| `VideoGamesPage.java` | Video games section navigation |
| `FilterPage.java` | Product filtering and sorting |
| `SaveAddedProducts.java` | Saved added products |
| `CreatingAddressPage.java` | Address management |
| `CheckOutPage.java` | Checkout |

## 🐛 Troubleshooting

### Common Issues:

1. **ChromeDriver Issues**:
   ```bash
   mvn clean install  # Re-download WebDriverManager dependencies
   ```

2. **Element Not Found**:
   - Check if Amazon UI has changed
   - Increase wait times in properties file

3. **Login Failures**:
   - Verify credentials in properties file
   - Check if CAPTCHA is required

4. **Test Timeouts**:
   - Increase explicit wait time
   - Check internet connectivity

### Debug Mode
Run tests with debug logging:
```bash
mvn test -Dlog4j.configuration=debug
```

## 📋 Test Execution Checklist

Before running tests, ensure:
- [ ] Valid Amazon Egypt account credentials configured
- [ ] Stable internet connection
- [ ] Chrome browser is up to date
- [ ] No existing items in Amazon cart
- [ ] Test environment has sufficient memory (minimum 4GB RAM)
