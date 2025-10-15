package pageobjects;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import util.BaseTest;

import java.time.Duration;
import java.util.List;

public class DragPage {
    private final AndroidDriver driver;

    public DragPage() {
        this.driver = BaseTest.getDriver();
    }

    public void dragCircleToTarget() {
        // Fallback to generic drag handle/target ids used in WDIO app versions
        WebElement circle;
        try {
            circle = driver.findElement(AppiumBy.accessibilityId("drag-l1"));
        } catch (Exception e) {
            circle = driver.findElement(AppiumBy.androidUIAutomator("descriptionContains(\"drag\")"));
        }
        WebElement target;
        try {
            target = driver.findElement(AppiumBy.accessibilityId("drop-l2"));
        } catch (Exception e) {
            target = driver.findElement(AppiumBy.androidUIAutomator("descriptionContains(\"drop\")"));
        }

        int startX = circle.getLocation().getX() + circle.getSize().getWidth() / 2;
        int startY = circle.getLocation().getY() + circle.getSize().getHeight() / 2;
        int endX = target.getLocation().getX() + target.getSize().getWidth() / 2;
        int endY = target.getLocation().getY() + target.getSize().getHeight() / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence drag = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), endX, endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(drag));
    }

    public String getResult() {
        try {
            WebElement result = driver.findElement(AppiumBy.androidUIAutomator("textContains(\"Dropped\")"));
            return result.getText();
        } catch (Exception ignore) { }
        try {
            WebElement result = driver.findElement(AppiumBy.id("android:id/message"));
            return result.getText();
        } catch (Exception ignore) { }
        return "";
    }
}


