
package util;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URL;
import java.time.Duration;

public class BaseTest {
    private static AndroidDriver driver;

    public static AndroidDriver getDriver() {
        return driver;
    }

    public static void setup(String appiumServerUrl, String deviceName, String appPackage, String appActivity) throws Exception {
        if (driver != null) {
            return;
        }
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName(deviceName)
            .setAppPackage(appPackage)
            .setAppActivity(appActivity)
            .setPlatformName("Android")
            .setNewCommandTimeout(Duration.ofSeconds(120));
        driver = new AndroidDriver(new URL(appiumServerUrl), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public static void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
