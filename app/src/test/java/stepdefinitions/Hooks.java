package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import util.BaseTest;

public class Hooks {

    @Before
    public void setUp() throws Exception {
        // Load configuration from properties files or system properties
        String server = util.Config.getAppiumServer();
        String device = util.Config.getDeviceName();
        String appPackage = util.Config.getAppPackage();
        String appActivity = util.Config.getAppActivity();

        BaseTest.setup(server, device, appPackage, appActivity);
    }

    @After
    public void tearDown() {
        BaseTest.tearDown();
    }
}
