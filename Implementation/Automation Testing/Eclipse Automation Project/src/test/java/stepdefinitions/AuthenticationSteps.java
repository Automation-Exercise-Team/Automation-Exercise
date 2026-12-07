package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.AuthenticationPage;

public class AuthenticationSteps {

    private AuthenticationPage authPage;
    // Existing account created manually, used by the login scenarios
    private static final String VALID_EMAIL = "loloaa.depi.auth2026@test.com";
    private static final String VALID_PASSWORD = "Test@1234";

    // Create the page object the first time a step needs it
    private AuthenticationPage getAuthPage() {
        if (authPage == null) {
            authPage = new AuthenticationPage(BaseTest.driver);
        }
        return authPage;
        
    }
    @Given("the user is on the signup login page")
    public void the_user_is_on_the_signup_login_page() {
        getAuthPage().openSignupLoginPage();
    }
    @When("the user enters a new name and email address")
    public void the_user_enters_a_new_name_and_email_address() {
        String uniqueEmail = "loloaa" + System.currentTimeMillis() + "@test.com";
        getAuthPage().enterSignupDetails("Loloaa", uniqueEmail);
    }
    @When("the user submits the signup form")
    public void the_user_submits_the_signup_form() {
        getAuthPage().clickSignupButton();
    }
    @Then("the account information form should be visible")
    public void the_account_information_form_should_be_visible() {
        Assert.assertTrue(
            getAuthPage().isAccountInformationVisible(),
            "Account information form is not visible"
        );
    }
    @When("the user fills in all required account information")
    public void the_user_fills_in_all_required_account_information() {
        AuthenticationPage page = getAuthPage();

        page.fillTitleAndPassword("Test@1234");
        page.selectDateOfBirth("10", "5", "1995");
        page.selectCheckboxes();
        page.fillAddressDetails("Loloaa", "Mohamed", "DEPI", "123 Test Street", "Apt 4");
        page.fillContactDetails("Canada", "Ontario", "Toronto", "M5V2T6", "5551234567");
    }
    @When("the user creates the account")
    public void the_user_creates_the_account() {
        getAuthPage().clickCreateAccount();
    }
    @Then("the account should be created successfully")
    public void the_account_should_be_created_successfully() {
        Assert.assertTrue(
            getAuthPage().isAccountCreatedVisible(),
            "Account created message is not visible"
        );
    }
    @When("the user logs in with valid email and password")
    public void the_user_logs_in_with_valid_email_and_password() {
        getAuthPage().login(VALID_EMAIL, VALID_PASSWORD);
    }
    @Then("the user should be logged in successfully")
    public void the_user_should_be_logged_in_successfully() {
        Assert.assertTrue(
            getAuthPage().isLoggedIn(),
            "User is not logged in"
        );
    }
    @When("the user logs in with incorrect email and password")
    public void the_user_logs_in_with_incorrect_email_and_password() {
        String wrongEmail = "wrong" + System.currentTimeMillis() + "@test.com";
        getAuthPage().login(wrongEmail, "WrongPass999");
    }
    @Then("the incorrect login error message should be displayed")
    public void the_incorrect_login_error_message_should_be_displayed() {
        Assert.assertEquals(
            getAuthPage().getLoginErrorMessage(),
            "Your email or password is incorrect!",
            "Incorrect login error message is not as expected"
        );
    }
    @Given("the user is logged in")
    public void the_user_is_logged_in() {
        getAuthPage().openSignupLoginPage();
        getAuthPage().login(VALID_EMAIL, VALID_PASSWORD);
    }
    @When("the user clicks the logout button")
    public void the_user_clicks_the_logout_button() {
        getAuthPage().logout();
    }
    @Then("the user should be redirected to the login page")
    public void the_user_should_be_redirected_to_the_login_page() {
        Assert.assertTrue(
            getAuthPage().isLoginPageVisible(),
            "Login page is not visible after logout"
        );
    }
    @When("the user enters a name and an already registered email")
    public void the_user_enters_a_name_and_an_already_registered_email() {
        getAuthPage().enterSignupDetails("Loloaa", VALID_EMAIL);
    }

    @Then("the existing email error message should be displayed")
    public void the_existing_email_error_message_should_be_displayed() {
        Assert.assertEquals(
            getAuthPage().getExistingEmailErrorMessage(),
            "Email Address already exist!",
            "Existing email error message is not as expected"
        );
    }
}