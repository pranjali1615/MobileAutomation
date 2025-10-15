# Mobile BDD Automation Framework

A professional Appium + Cucumber BDD framework for mobile app testing with support for local emulators and cloud devices.

## 🚀 Features

- **Modern Appium 8.x** with UiAutomator2Options
- **Cucumber BDD** with JUnit 5 Platform Engine
- **Page Object Model** for maintainable test code
- **Multi-environment support** (local, cloud)
- **Comprehensive reporting** (HTML + JSON)
- **Tag-based test execution** (@smoke, @regression)
- **Configuration management** via properties files

## 📋 Prerequisites (Client quick start)

### Required Software
- **Java 17+** (framework uses Java 21)
- **Android Studio** with Android SDK
- **Node.js LTS** (for Appium)
- **Appium Server 2.x**

### Android Setup
1. Install Android Studio and create an emulator
2. Set environment variables:
   ```bash
   ANDROID_HOME=C:\Users\%USERNAME%\AppData\Local\Android\Sdk
   JAVA_HOME=C:\Program Files\Java\jdk-21
   ```
3. Verify setup:
   ```bash
   adb devices
   ```

### Appium 2 Installation
```bash
# Install Appium globally
npm install -g appium

# Install Android driver
appium driver install uiautomator2

# Verify installation
appium driver list
  ```

## 🏗️ Project Structure

```
mobile-bdd-automation/
├── app/
│   ├── src/
│   │   ├── main/java/mobile/automation/project/
│   │   └── test/
│   │       ├── java/
│   │       │   ├── pageobjects/          # Page Object Model
│   │       │   ├── runners/              # Test runners
│   │       │   ├── stepdefinitions/      # Cucumber step definitions
│   │       │   └── util/                 # Utilities (BaseTest, Config)
│   │       └── resources/
│   │           ├── config/               # Environment configurations
│   │           └── features/             # Cucumber feature files
│   └── build.gradle
├── gradle/
└── README.md
```

## ⚙️ Configuration

### Environment Configuration
The framework supports multiple environments via properties files:

- `src/test/resources/config/local.properties` - Local emulator
- `src/test/resources/config/cloud.properties` - Cloud devices (BrowserStack/Sauce)

### System Properties Override
You can override any configuration via system properties:

```bash
-Denv=local
-Ddevice.name=your_device_name
-Dapp.package=com.your.app
-Dapp.activity=.YourActivity
```

## 🚀 Running Tests

### 1. Start Services
```bash
# Start Android emulator or connect device
# Verify device is connected
adb devices

# Start Appium server
appium
```

### 2. Execute Tests

#### Run All Tests
```bash
./gradlew :app:test
```

#### Run with Specific Environment
```bash
./gradlew :app:test -Denv=local
```

#### Run with device serial
```bash
./gradlew :app:test -Ddevice.name=emulator-5554
```

#### Run by Tags
```bash
# Smoke tests only
./gradlew :app:test -cucumber.filter.tags="@smoke"

# Regression tests only
./gradlew :app:test - cucumber.filter.tags="@regression"

# Exclude smoke tests
./gradlew :app:test - cucumber.filter.tags="not @smoke"
```

### 3. View Reports
After test execution, reports are available at:
- **Gradle Unit Test report**: `app/build/reports/tests/test/index.html`
- **Cucumber HTML**: `app/target/cucumber-reports.html` (from `@CucumberOptions`)

## 📱 Cloud Device Testing

### BrowserStack Setup
1. Update `config/cloud.properties`:
```properties
appium.server=https://hub-cloud.browserstack.com/wd/hub
browserstack.user=your_username
browserstack.key=your_access_key
```

2. Run tests:
```bash
./gradlew :app:test -Denv=cloud
```

### Sauce Labs Setup
1. Update `config/cloud.properties`:
```properties
appium.server=https://ondemand.us-west-1.saucelabs.com:443/wd/hub
sauce.user=your_username
sauce.key=your_access_key
```

## 🧪 Test Scenarios

The framework includes sample test scenarios:

- **App Launch Verification** (@smoke @regression)
- **App Title Validation** (@regression)
- **Basic Navigation** (@smoke)

### Adding New Tests

1. **Create Feature File**:
```gherkin
Feature: New Feature
  @smoke
  Scenario: Test scenario
    Given some precondition
    When I perform an action
    Then I should see expected result
```

2. **Implement Step Definitions**:
```java
@Given("some precondition")
public void some_precondition() {
    // Implementation
}
```

3. **Create Page Objects**:
```java
public class NewPage {
    private final AndroidDriver driver;
    
    public NewPage() {
        this.driver = BaseTest.getDriver();
    }
    
    public void performAction() {
        // Page action implementation
    }
}
```

## 🔧 Framework Components

### BaseTest
Centralized driver management with modern Appium 8.x APIs:
- UiAutomator2Options for Android
- Proper driver lifecycle management
- Thread-safe driver access

### Config
Environment-specific configuration management:
- Properties file loading
- System property overrides
- Default value fallbacks

### Page Objects
Maintainable test code with Page Object Model:
- Encapsulated element interactions
- Reusable page methods
- Clear separation of concerns

### Hooks
Cucumber lifecycle management:
- Driver initialization
- Test cleanup
- Configuration loading

## 📊 Best Practices

### Test Design
- Use descriptive scenario names
- Implement proper page objects
- Keep step definitions focused
- Use meaningful assertions

### Maintenance
- Regular dependency updates
- Consistent naming conventions
- Comprehensive logging
- Clear error messages

### Performance
- Efficient element location strategies
- Appropriate wait strategies
- Resource cleanup
- Parallel execution support

## 🐛 Troubleshooting

### Common Issues

1. **Device not found**:
   - Verify `adb devices` shows your device
   - Check device name in configuration

2. **Appium connection failed**:
   - Ensure Appium server is running
   - Check server URL in configuration

3. **App not launching**:
   - Verify app package and activity names
   - Ensure app is installed on device

4. **Session not created (404) on Appium 2)**:
   - Ensure server URL does NOT include `/wd/hub`
   - Example: `http://127.0.0.1:4723`

### Debug Mode
Run tests with debug logging:
```bash
./gradlew :app:test --debug
```

## 📈 Extending the Framework

### Adding New Platforms
1. Create platform-specific options classes
2. Update BaseTest for multi-platform support
3. Add platform-specific page objects

### Integration with CI/CD
1. Add test execution to build pipeline
2. Configure cloud device access
3. Set up report publishing
4. Implement test result notifications

## 📞 Support

For questions or issues:
1. Check the troubleshooting section
2. Review configuration files
3. Verify all prerequisites are met
4. Check test execution logs

## 📄 License

This framework is provided as-is for demonstration purposes.
