package pageobjects;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import util.BaseTest;

public class ListPage {
    private final AndroidDriver driver;

    public ListPage() {
        this.driver = BaseTest.getDriver();
    }

    public void selectItem(String itemText) {
        // In WDIO app, list items appear under Swipe. Try exact text, then scroll.
        try {
            WebElement item = driver.findElement(AppiumBy.androidUIAutomator("text(\"" + itemText + "\")"));
            item.click();
            return;
        } catch (Exception ignore) { }
        // Scroll until visible
        String uiScrollables = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"" + itemText + "\"))";
        WebElement item = driver.findElement(AppiumBy.androidUIAutomator(uiScrollables));
        item.click();
    }

    public boolean detailsVisibleFor(String itemText) {
        try {
            WebElement detail = driver.findElement(AppiumBy.androidUIAutomator("textContains(\"" + itemText + "\")"));
            return detail.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}


