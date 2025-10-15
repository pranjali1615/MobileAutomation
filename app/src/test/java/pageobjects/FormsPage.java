package pageobjects;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import util.BaseTest;

public class FormsPage {
    private final AndroidDriver driver;

    public FormsPage() {
        this.driver = BaseTest.getDriver();
    }

    public boolean isVisible() {
        try {
            WebElement title = driver.findElement(AppiumBy.androidUIAutomator("textContains(\"Forms\")"));
            return title.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void enterText(String text) {
        WebElement input;
        try {
            input = driver.findElement(AppiumBy.accessibilityId("input-text"));
        } catch (Exception e) {
            input = driver.findElement(AppiumBy.className("android.widget.EditText"));
        }
        input.clear();
        input.sendKeys(text);
    }

    public void toggleSwitchOn() {
        WebElement toggle;
        try {
            toggle = driver.findElement(AppiumBy.accessibilityId("switch"));
        } catch (Exception e) {
            toggle = driver.findElement(AppiumBy.androidUIAutomator("className(\"android.widget.Switch\")"));
        }
        if ("OFF".equalsIgnoreCase(toggle.getAttribute("text")) || "false".equalsIgnoreCase(toggle.getAttribute("checked"))) {
            toggle.click();
        }
    }

    public void submit() {
        WebElement button;
        try {
            button = driver.findElement(AppiumBy.accessibilityId("button-Active"));
        } catch (Exception e) {
            button = driver.findElement(AppiumBy.androidUIAutomator("textContains(\"Active\")"));
        }
        button.click();
        // Accept native alert if appears
        try {
            WebElement ok = driver.findElement(AppiumBy.id("android:id/button1"));
            ok.click();
        } catch (Exception ignore) { }
    }

    public String getConfirmation() {
        try {
            WebElement msg = driver.findElement(AppiumBy.id("android:id/message"));
            return msg.getText();
        } catch (Exception ignore) { }
        try {
            WebElement msg = driver.findElement(AppiumBy.androidUIAutomator("textContains(\"submitted\")"));
            return msg.getText();
        } catch (Exception ignore) { }
        try {
            WebElement msg = driver.findElement(AppiumBy.accessibilityId("message"));
            return msg.getText();
        } catch (Exception ignore) { }
        return "";
    }
}


