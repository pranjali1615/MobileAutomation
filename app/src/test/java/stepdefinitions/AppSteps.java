package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.FormsPage;
import pageobjects.ListPage;
import pageobjects.DragPage;

public class AppSteps {
    
    @Given("the app is launched")
    public void app_is_launched() {
        // App is launched in Hooks
        System.out.println("App launched successfully");
    }

    @Then("the home screen is displayed")
    public void home_screen_displayed() {
        HomePage homePage = new HomePage();
        homePage.waitForPageToLoad();
        boolean visible = homePage.isVisible();
        Assert.assertTrue("Expected Home screen to be visible", visible);
        System.out.println("Home screen verification completed");
    }

    @Then("the app title should be {string}")
    public void the_app_title_should_be(String expectedTitle) {
        HomePage homePage = new HomePage();
        String actualTitle = homePage.getPageTitle();
        Assert.assertEquals("Expected title: " + expectedTitle + ", but got: " + actualTitle, expectedTitle, actualTitle);
    }

    @When("I wait for the app to load")
    public void i_wait_for_the_app_to_load() {
        HomePage homePage = new HomePage();
        homePage.waitForPageToLoad();
        System.out.println("Waiting for app to load...");
    }

    @Then("the app should be responsive")
    public void the_app_should_be_responsive() {
        HomePage homePage = new HomePage();
        boolean isVisible = homePage.isVisible();
        Assert.assertTrue("App should be responsive and visible", isVisible);
        System.out.println("App responsiveness verified");
    }

    @When("I navigate to the Login screen")
    public void i_navigate_to_login() {
        HomePage homePage = new HomePage();
        homePage.openLogin();
        LoginPage loginPage = new LoginPage();
        Assert.assertTrue("Login page should be visible", loginPage.isVisible());
    }

    @When("I login with username {string} and password {string}")
    public void i_login_with_credentials(String username, String password) {
        LoginPage loginPage = new LoginPage();
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.tapLogin();
    }

    @Then("I should see a success message {string}")
    public void i_should_see_success_message(String expected) {
        LoginPage loginPage = new LoginPage();
        String actual = loginPage.getMessage();
        Assert.assertTrue("Expected message to contain: " + expected + ", but got: " + actual, actual.contains(expected));
    }

    @When("I navigate to the Forms screen")
    public void i_navigate_to_forms() {
        HomePage homePage = new HomePage();
        homePage.openForms();
        FormsPage formsPage = new FormsPage();
        Assert.assertTrue("Forms page should be visible", formsPage.isVisible());
    }

    @When("I enter {string} into the input field")
    public void i_enter_into_input_field(String text) {
        FormsPage formsPage = new FormsPage();
        formsPage.enterText(text);
    }

    @When("I toggle the switch on")
    public void i_toggle_switch_on() {
        FormsPage formsPage = new FormsPage();
        formsPage.toggleSwitchOn();
    }

    @When("I submit the form")
    public void i_submit_the_form() {
        FormsPage formsPage = new FormsPage();
        formsPage.submit();
    }

    @Then("I should see a confirmation {string}")
    public void i_should_see_confirmation(String expected) {
        FormsPage formsPage = new FormsPage();
        String actual = formsPage.getConfirmation();
        Assert.assertTrue("Expected confirmation to contain: " + expected + ", but got: " + actual, actual.contains(expected));
    }

    @When("I navigate to the Swipe or List screen")
    public void i_navigate_to_list() {
        HomePage homePage = new HomePage();
        homePage.openSwipeOrList();
    }

    @When("I select list item {string}")
    public void i_select_list_item(String item) {
        ListPage listPage = new ListPage();
        listPage.selectItem(item);
    }

    @Then("I should see details for {string}")
    public void i_should_see_details_for(String item) {
        ListPage listPage = new ListPage();
        Assert.assertTrue("Expected details for: " + item, listPage.detailsVisibleFor(item));
    }

    @When("I navigate to the Drag screen")
    public void i_navigate_to_drag() {
        HomePage homePage = new HomePage();
        homePage.openDrag();
    }

    @When("I drag the circle onto the target")
    public void i_drag_circle_to_target() {
        DragPage dragPage = new DragPage();
        dragPage.dragCircleToTarget();
    }

    @Then("the drag-and-drop result should be {string}")
    public void drag_and_drop_result_should_be(String expected) {
        DragPage dragPage = new DragPage();
        String actual = dragPage.getResult();
        Assert.assertTrue("Expected result to contain: " + expected + ", but got: " + actual, actual.contains(expected));
    }
}
