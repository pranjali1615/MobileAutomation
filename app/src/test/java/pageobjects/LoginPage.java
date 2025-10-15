package pageobjects;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import util.BaseTest;

public class LoginPage {
    private final AndroidDriver driver;

    public LoginPage() {
        this.driver = BaseTest.getDriver();
    }

    public boolean isVisible() {
        try {
            WebElement title = driver.findElement(AppiumBy.androidUIAutomator("text(\"Login\")"));
            return title.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void enterUsername(String username) {
        // WDIO demo app commonly uses accessibility id for inputs
        WebElement userField;
        try {
            userField = driver.findElement(AppiumBy.accessibilityId("input-email"));
        } catch (Exception e) {
            userField = driver.findElement(AppiumBy.androidUIAutomator("textContains(\"Email\")"));
        }
        userField.clear();
        userField.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passField;
        try {
            passField = driver.findElement(AppiumBy.accessibilityId("input-password"));
        } catch (Exception e) {
            passField = driver.findElement(AppiumBy.androidUIAutomator("textContains(\"Password\")"));
        }
        passField.clear();
        passField.sendKeys(password);
    }

    public void tapLogin() {
        WebElement loginButton;
        try {
            loginButton = driver.findElement(AppiumBy.accessibilityId("button-LOGIN"));
        } catch (Exception e) {
            loginButton = driver.findElement(AppiumBy.androidUIAutomator("text(\"LOGIN\")"));
        }
        loginButton.click();
    }

    public String getMessage() {
        // Prefer Android system dialog message id if present
        try {
            WebElement alertMsg = driver.findElement(AppiumBy.id("android:id/message"));
            return alertMsg.getText();
        } catch (Exception ignore) { }
        try {
            WebElement message = driver.findElement(AppiumBy.androidUIAutomator("textContains(\"logged in\")"));
            return message.getText();
        } catch (Exception ignore) { }
        try {
            WebElement message = driver.findElement(AppiumBy.accessibilityId("message"));
            return message.getText();
        } catch (Exception ignore) { }
        return "";
    }

    public void acceptOkIfPresent() {
        try {
            WebElement ok = driver.findElement(AppiumBy.id("android:id/button1"));
            ok.click();
        } catch (Exception ignore) { }
    }
}


