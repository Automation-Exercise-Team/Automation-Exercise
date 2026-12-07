package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.AuthenticationPage;
import pages.CheckoutPage;

public class CheckoutSteps {

    // Shared account for TC16. REPLACE these with the account the team agreed on
    private static final String SHARED_EMAIL = "REPLACE_WITH_SHARED_EMAIL";
    private static final String SHARED_PASSWORD = "REPLACE_WITH_SHARED_PASSWORD";

    // Test data for new accounts
    private static final String PASSWORD = "Test@1234";
    private static final String FIRST_NAME = "Loloaa";
    private static final String LAST_NAME = "Mohamed";
    private static final String COMPANY = "DEPI";
    private static final String ADDRESS = "123 Test Street";
    private static final String ADDRESS2 = "Apt 4";
    private static final String COUNTRY = "Canada";
    private static final String STATE = "Ontario";
    private static final String CITY = "Toronto";
    private static final String ZIPCODE = "M5V2T6";
    private static final String MOBILE = "5551234567";

    private CheckoutPage checkoutPage;
    private AuthenticationPage authPage;
    private String email;
    private long downloadStartTime;

    // Create the page objects the first time a step needs them
    private CheckoutPage getCheckoutPage() {
        if (checkoutPage == null) {
            checkoutPage = new CheckoutPage(BaseTest.driver);
        }
        return checkoutPage;
    }

    private AuthenticationPage getAuthPage() {
        if (authPage == null) {
            authPage = new AuthenticationPage(BaseTest.driver);
        }
        return authPage;
    }

    // Fill in the signup form and create a new account with a unique email
    private void fillSignupFormAndCreateAccount() {
        email = "checkout" + System.currentTimeMillis() + "@test.com";
        AuthenticationPage page = getAuthPage();

        page.enterSignupDetails(FIRST_NAME + " " + LAST_NAME, email);
        page.clickSignupButton();
        page.fillTitleAndPassword(PASSWORD);
        page.selectDateOfBirth("10", "5", "1995");
        getCheckoutPage().selectNewsletterAndOptinWithJs();
        page.fillAddressDetails(FIRST_NAME, LAST_NAME, COMPANY, ADDRESS, ADDRESS2);
        page.fillContactDetails(COUNTRY, STATE, CITY, ZIPCODE, MOBILE);
        page.clickCreateAccount();

        Assert.assertTrue(page.isAccountCreatedVisible(), "Account created message is not visible");
    }

    // ---------- Given ----------

    @Given("the checkout user opens the home page")
    public void the_checkout_user_opens_the_home_page() {
        getCheckoutPage().openHomePage();
    }

    // ---------- When ----------

    @When("the checkout user registers a new account from the signup page")
    public void the_checkout_user_registers_a_new_account_from_the_signup_page() {
        getAuthPage().openSignupLoginPage();
        fillSignupFormAndCreateAccount();
    }

    @When("the checkout user fills the signup form and creates an account")
    public void the_checkout_user_fills_the_signup_form_and_creates_an_account() {
        fillSignupFormAndCreateAccount();
    }

    @When("the checkout user chooses Register Login from the checkout popup")
    public void the_checkout_user_chooses_register_login_from_the_checkout_popup() {
        getCheckoutPage().clickRegisterLoginInPopup();
    }

    @When("the checkout user continues after account creation")
    public void the_checkout_user_continues_after_account_creation() {
        getCheckoutPage().clickContinueAfterAccountCreated();
    }

    @When("the checkout user logs in with the shared test account")
    public void the_checkout_user_logs_in_with_the_shared_test_account() {
        getAuthPage().openSignupLoginPage();
        getAuthPage().login(SHARED_EMAIL, SHARED_PASSWORD);
        Assert.assertTrue(getCheckoutPage().isLoggedInVisible(),
            "Login failed. Check SHARED_EMAIL and SHARED_PASSWORD");
    }

    @When("the checkout user adds the first product to the cart")
    public void the_checkout_user_adds_the_first_product_to_the_cart() {
        getCheckoutPage().addFirstProductToCart();
    }

    @When("the checkout user opens the cart and proceeds to checkout")
    public void the_checkout_user_opens_the_cart_and_proceeds_to_checkout() {
        getCheckoutPage().openCartPage();
        getCheckoutPage().clickProceedToCheckout();
    }

    @When("the checkout user places the order with a comment")
    public void the_checkout_user_places_the_order_with_a_comment() {
        getCheckoutPage().addOrderComment("Checkout automation test comment");
        getCheckoutPage().clickPlaceOrder();
    }

    @When("the checkout user enters valid test payment details and confirms")
    public void the_checkout_user_enters_valid_test_payment_details_and_confirms() {
        getCheckoutPage().enterPaymentDetails("Test User", "4111111111111111", "123", "12", "2028");
        getCheckoutPage().clickPayAndConfirm();
    }

    @When("the checkout user downloads the invoice")
    public void the_checkout_user_downloads_the_invoice() {
        downloadStartTime = System.currentTimeMillis();
        getCheckoutPage().clickDownloadInvoice();
    }

    @When("the checkout user deletes the account")
    public void the_checkout_user_deletes_the_account() {
        getCheckoutPage().clickDeleteAccount();
    }

    // ---------- Then ----------

    @Then("the checkout address details should be visible")
    public void the_checkout_address_details_should_be_visible() {
        Assert.assertTrue(getCheckoutPage().isAddressDetailsVisible(),
            "Address details are not visible on the checkout page");
    }

    @Then("the checkout address details should match the registration details")
    public void the_checkout_address_details_should_match_the_registration_details() {
        String[] addressBoxes = {
            getCheckoutPage().getDeliveryAddressText(),
            getCheckoutPage().getBillingAddressText()
        };

        for (String text : addressBoxes) {
            Assert.assertTrue(text.contains(FIRST_NAME), "First name missing: " + text);
            Assert.assertTrue(text.contains(LAST_NAME), "Last name missing: " + text);
            Assert.assertTrue(text.contains(ADDRESS), "Address missing: " + text);
            Assert.assertTrue(text.contains(CITY), "City missing: " + text);
            Assert.assertTrue(text.contains(ZIPCODE), "Zipcode missing: " + text);
        }
    }

    @Then("the checkout order should be placed successfully")
    public void the_checkout_order_should_be_placed_successfully() {
        Assert.assertTrue(getCheckoutPage().isOrderPlacedVisible(),
            "ORDER PLACED! message is not visible");
    }

    @Then("the checkout invoice should be downloaded")
    public void the_checkout_invoice_should_be_downloaded() {
        Assert.assertTrue(getCheckoutPage().isInvoiceDownloaded(downloadStartTime),
            "No non-empty invoice file was found in the Downloads folder");
    }

    @Then("the checkout account should be deleted")
    public void the_checkout_account_should_be_deleted() {
        Assert.assertTrue(getCheckoutPage().isAccountDeletedVisible(),
            "ACCOUNT DELETED! message is not visible");
    }
}