package stepdefinitions;

import org.testng.Assert;

import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import pages.ContactUsPage;

public class ContactUsSteps {

    private ContactUsPage contactUsPage;

    private ContactUsPage getContactUsPage() {
        if (contactUsPage == null) {
            contactUsPage = new ContactUsPage(BaseTest.driver);
        }
        return contactUsPage;
    }

    @Given("the user opens the Contact Us page")
    public void the_user_opens_the_contact_us_page() {
        getContactUsPage().openContactUsPage();
    }

    @Then("the Get In Touch section should be visible")
    public void the_get_in_touch_section_should_be_visible() {
        Assert.assertTrue(
            getContactUsPage().isGetInTouchVisible(),
            "Get In Touch section is not visible"
        );
    }

    @When("the user fills the Contact Us form")
    public void the_user_fills_the_contact_us_form() {

        getContactUsPage().fillContactForm(
            "Menna",
            "menna.depi2026@test.com",
            "Testing",
            "This is a test message"
        );
    }

    @When("the user uploads a file")
    public void the_user_uploads_a_file() {

    	String filePath = System.getProperty("user.dir")
    	        + "/src/test/resources/features/testdata/testfile.txt";

        getContactUsPage().uploadContactFile(filePath);

        Assert.assertEquals(
            getContactUsPage().getUploadedFileName(),
            "testfile.txt",
            "File was not uploaded correctly"
        );
    }

    @When("the user submits the Contact Us form")
    public void the_user_submits_the_contact_us_form() {
        getContactUsPage().submitContactForm();
    }

    @Then("the confirmation alert should be accepted")
    public void the_confirmation_alert_should_be_accepted() {

        String alertText =
                getContactUsPage().acceptConfirmationAlert();

        Assert.assertEquals(
            alertText,
            "Press OK to proceed!",
            "Confirmation alert text is incorrect"
        );
    }

    @Then("the success message should be displayed")
    public void the_success_message_should_be_displayed() {

        Assert.assertTrue(
            getContactUsPage().isSuccessMessageVisible(),
            "Success message is not visible"
        );
    }

    @Then("the Contact Us form should disappear")
    public void the_contact_us_form_should_disappear() {

        Assert.assertTrue(
            getContactUsPage().isContactFormNotVisible(),
            "Contact Us form is still visible"
        );
    }

    @Then("the Home button should be visible")
    public void the_home_button_should_be_visible() {

        Assert.assertTrue(
            getContactUsPage().isHomeButtonVisible(),
            "Home button is not visible"
        );
    }

    // Steps for TC07 - Verify Test Cases Page
    @Given("the user launches the application")
    public void the_user_launches_the_application() {
        BaseTest.driver.get("https://automationexercise.com/");
    }

    @When("the user clicks on the Test Cases button")
    public void the_user_clicks_on_the_test_cases_button() {
        getContactUsPage().clickTestCasesLink();
    }

    @Then("the user should be navigated to the Test Cases page successfully")
    public void the_user_should_be_navigated_to_the_test_cases_page_successfully() {
        Assert.assertTrue(
            getContactUsPage().isTestCasesPageDisplayed(),
            "Test Cases page was not displayed as expected."
        );
    }

    // Steps for TC10 - Verify Subscription in home page
    @When("the user scrolls down to the footer and sees the Subscription section")
    public void the_user_scrolls_down_to_the_footer_and_sees_the_subscription_section() {
        Assert.assertTrue(
            getContactUsPage().scrollToFooterAndVerifySubscription(),
            "SUBSCRIPTION section is not visible in footer."
        );
    }

    @When("the user enters an email address and clicks the subscribe arrow button")
    public void the_user_enters_an_email_address_and_clicks_the_subscribe_arrow_button() {
        getContactUsPage().subscribeWithEmail("menna.sub2026@test.com");
    }

    @Then("the subscription success message should be visible")
    public void the_subscription_success_message_should_be_visible() {
        String actualMessage = getContactUsPage().getSubscriptionSuccessMessage();
        Assert.assertTrue(
            actualMessage.contains("You have been successfully subscribed!"),
            "Expected subscription success message, but got: " + actualMessage
        );
    }

    // Steps for TC25 - Verify Scroll Up using Arrow button
    @When("the user clicks the scroll up arrow button")
    public void the_user_clicks_the_scroll_up_arrow_button() {
        getContactUsPage().clickScrollUpArrow();
    }

    // Steps for TC26 - Verify Scroll Up without Arrow button
    @When("the user scrolls up to the top without clicking the arrow button")
    public void the_user_scrolls_up_to_the_top_without_clicking_the_arrow_button() {
        getContactUsPage().scrollUpWithoutArrow();
    }

    @Then("the top hero heading should be visible on the home page")
    public void the_top_hero_heading_should_be_visible_on_the_home_page() {
        Assert.assertTrue(
            getContactUsPage().isTopHeroHeadingVisible(),
            "Top hero heading was not visible after scrolling up."
        );
    }
}
