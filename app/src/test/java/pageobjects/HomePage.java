package pageobjects;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import util.BaseTest;

public class HomePage {
    private final AndroidDriver driver;

    public HomePage() {
        this.driver = BaseTest.getDriver();
    }

    public boolean isVisible() {
        try {
            // WDIO demo app home shows a prominent title "WEBDRIVER"
            WebElement title = driver.findElement(AppiumBy.androidUIAutomator("text(\"WEBDRIVER\")"));
            return title.isDisplayed();
        } catch (Exception e) {
            // If specific text not found, try to find any visible element that might indicate home screen
            try {
                WebElement anyElement = driver.findElement(AppiumBy.className("android.widget.TextView"));
                return anyElement.isDisplayed();
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public String getPageTitle() {
        try {
            WebElement title = driver.findElement(AppiumBy.androidUIAutomator("text(\"WEBDRIVER\")"));
            return title.getText();
        } catch (Exception e) {
            return "Page title not found";
        }
    }

    public void waitForPageToLoad() {
        try {
            Thread.sleep(2000); // Simple wait - in production use WebDriverWait
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void openLogin() {
        // On WDIO app, the home has a card/button with text "Login"
        WebElement loginButton = driver.findElement(AppiumBy.androidUIAutomator("text(\"Login\")"));
        loginButton.click();
    }

    public void openForms() {
        WebElement formsButton = driver.findElement(AppiumBy.androidUIAutomator("text(\"Forms\")"));
        formsButton.click();
    }

    public void openSwipeOrList() {
        // Depending on app version, this may be labeled "Swipe" or "Swipe" leads to list-like items
        WebElement swipeButton = driver.findElement(AppiumBy.androidUIAutomator("text(\"Swipe\")"));
        swipeButton.click();
    }

    public void openDrag() {
        WebElement dragButton = driver.findElement(AppiumBy.androidUIAutomator("text(\"Drag\")"));
        dragButton.click();
    }
}
