package stepdefinitions;

import org.testng.Assert;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;

public class CartSteps {

    CartPage cartPage = new CartPage(BaseTest.driver);

    // ---------- TC12 ----------

    @Given("the user opens the products page")
    public void theUserOpensTheProductsPage() {
        cartPage.openProductsPage();
    }

    @When("the user adds product {int} and continues shopping")
    public void theUserAddsProductAndContinuesShopping(int productId) {
        cartPage.addProductToCart(productId);
        cartPage.clickContinueShopping();
    }

    @When("the user adds product {int} and views the cart")
    public void theUserAddsProductAndViewsTheCart(int productId) {
        cartPage.addProductToCart(productId);
        cartPage.clickViewCart();
    }

    @Then("the cart should contain {int} products")
    public void theCartShouldContainProducts(int expectedCount) {
        Assert.assertEquals(cartPage.getProductsCountInCart(), expectedCount);
    }

    // ---------- TC13 ----------

    @Given("the user opens the home page")
    public void theUserOpensTheHomePage() {
        cartPage.openHomePage();
    }

    @Then("the home page should be visible")
    public void theHomePageShouldBeVisible() {
        Assert.assertTrue(cartPage.isHomePageVisible());
    }

    @When("the user clicks view product {int}")
    public void theUserClicksViewProduct(int productId) {
        cartPage.clickViewProduct(productId);
    }

    @Then("the product details page should be visible")
    public void theProductDetailsPageShouldBeVisible() {
        Assert.assertTrue(cartPage.isProductDetailsVisible());
    }

    @When("the user sets the quantity to {int}")
    public void theUserSetsTheQuantityTo(int quantity) {
        cartPage.setQuantity(quantity);
    }

    @When("the user clicks add to cart on the product details page")
    public void theUserClicksAddToCartOnTheProductDetailsPage() {
        cartPage.clickAddToCartOnDetails();
    }

    @When("the user clicks view cart")
    public void theUserClicksViewCart() {
        cartPage.clickViewCart();
    }

    @Then("the product quantity in the cart should be {int}")
    public void theProductQuantityInTheCartShouldBe(int expectedQuantity) {
        Assert.assertEquals(cartPage.getQuantityInCart(), expectedQuantity);
    }

    // ---------- TC17 ----------

    @When("the user removes product {int} from the cart")
    public void theUserRemovesProductFromTheCart(int productId) {
        cartPage.removeProductFromCart(productId);
    }

    @Then("product {int} should be removed from the cart")
    public void productShouldBeRemovedFromTheCart(int productId) {
        Assert.assertTrue(cartPage.isProductRemovedFromCart(productId));
    }

    // ---------- TC11 ----------

    @When("the user clicks the cart button in the header")
    public void theUserClicksTheCartButtonInTheHeader() {
        cartPage.clickCartLinkInHeader();
    }

    @Then("the cart page should be visible")
    public void theCartPageShouldBeVisible() {
        Assert.assertTrue(cartPage.isCartPageVisible());
    }

    @When("the user scrolls down to the footer of the cart page")
    public void theUserScrollsDownToTheFooterOfTheCartPage() {
        cartPage.scrollToFooter();
    }

    @Then("the cart page subscription text should be visible")
    public void theCartPageSubscriptionTextShouldBeVisible() {
        Assert.assertTrue(cartPage.isSubscriptionTextVisible());
    }

    @When("the user subscribes from the cart page with email {string}")
    public void theUserSubscribesFromTheCartPageWithEmail(String email) {
        cartPage.subscribeWithEmail(email);
    }

    @Then("the cart page subscription success message should be visible")
    public void theCartPageSubscriptionSuccessMessageShouldBeVisible() {
        Assert.assertTrue(cartPage.isSubscriptionSuccessMessageVisible());
    }

    // ---------- TC22 ----------

    @When("the user scrolls down to the bottom of the home page")
    public void theUserScrollsDownToTheBottomOfTheHomePage() {
        cartPage.scrollToFooter();
    }

    @Then("the recommended items section should be visible")
    public void theRecommendedItemsSectionShouldBeVisible() {
        Assert.assertTrue(cartPage.isRecommendedItemsVisible());
    }

    @When("the user adds a product from the recommended items to the cart")
    public void theUserAddsAProductFromTheRecommendedItemsToTheCart() {
        cartPage.addRecommendedProductToCart();
    }

    @Then("the recommended product should be displayed in the cart page")
    public void theRecommendedProductShouldBeDisplayedInTheCartPage() {
        Assert.assertTrue(cartPage.isRecommendedProductInCart());
    }

    // ---------- TC20 ----------

    @When("the user clicks the products button in the header")
    public void theUserClicksTheProductsButtonInTheHeader() {
        cartPage.clickProductsLinkInHeader();
    }

    @Then("the all products page should be visible")
    public void theAllProductsPageShouldBeVisible() {
        Assert.assertTrue(cartPage.isAllProductsPageVisible());
    }

    @When("the user searches for the product {string}")
    public void theUserSearchesForTheProduct(String productName) {
        cartPage.searchForProduct(productName);
    }

    @Then("the searched products title should be visible")
    public void theSearchedProductsTitleShouldBeVisible() {
        Assert.assertTrue(cartPage.isSearchedProductsTitleVisible());
    }

    @Then("the searched products should be visible")
    public void theSearchedProductsShouldBeVisible() {
        Assert.assertTrue(cartPage.areSearchResultsVisible());
    }

    @When("the user adds all searched products to the cart")
    public void theUserAddsAllSearchedProductsToTheCart() {
        cartPage.addAllSearchedProductsToCart();
    }

    @Then("the searched products should be displayed in the cart")
    public void theSearchedProductsShouldBeDisplayedInTheCart() {
        Assert.assertTrue(cartPage.areSearchedProductsInCart());
    }

    @When("the user clicks the signup login button")
    public void theUserClicksTheSignupLoginButton() {
        cartPage.clickSignupLoginLink();
    }

    @When("the user logs in with email {string} and password {string}")
    public void theUserLogsInWithEmailAndPassword(String email, String password) {
        cartPage.login(email, password);
    }

    @Then("the user should be logged in")
    public void theUserShouldBeLoggedIn() {
        Assert.assertTrue(cartPage.isLoggedInAsVisible());
    }
}