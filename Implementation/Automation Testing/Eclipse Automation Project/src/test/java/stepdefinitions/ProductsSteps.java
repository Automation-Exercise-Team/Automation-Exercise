package stepdefinitions;

import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import base.BaseTest;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductsPage;

public class ProductsSteps {

    private ProductsPage productsPage;

    // TC08

    @When("the user navigates to the products page for TC08")
    public void theUserNavigatesToProductsPageForTC08() {
        productsPage = new ProductsPage(BaseTest.driver);
        productsPage.openProductsPage();
    }

    @Then("the all products page should be visible for TC08")
    public void theAllProductsPageShouldBeVisibleForTC08() {
        Assert.assertTrue(productsPage.isAllProductsPageVisible());
    }

    @Then("the products list should be visible")
    public void theProductsListShouldBeVisible() {
        Assert.assertTrue(productsPage.areProductsVisible());
    }

    @When("the user views the first product")
    public void theUserViewsTheFirstProduct() {
        productsPage.clickFirstViewProduct();
    }

    @Then("the first product details should be visible")
    public void theFirstProductDetailsShouldBeVisible() {
        Assert.assertTrue(productsPage.isProductDetailsVisible());
    }

    // TC09

    @When("the user clicks Products for TC09")
    public void theUserClicksProductsForTC09() {
        productsPage = new ProductsPage(BaseTest.driver);

        WebElement productsButton = BaseTest.driver.findElement(
            By.cssSelector("a[href='/products']")
        );

        ((JavascriptExecutor) BaseTest.driver).executeScript(
            "arguments[0].click();", productsButton
        );
    }

    @Then("the All Products page should be visible for TC09")
    public void theAllProductsPageShouldBeVisibleForTC09() {
        Assert.assertTrue(productsPage.isAllProductsPageVisible());
    }

    @When("the user searches for product {string} for TC09")
    public void theUserSearchesForProductForTC09(String productName) {
        productsPage.searchProduct(productName);
    }

    @Then("the Searched Products title should be visible for TC09")
    public void theSearchedProductsTitleShouldBeVisibleForTC09() {
        Assert.assertTrue(productsPage.isSearchedProductsTitleVisible());
    }

    @Then("the related search results should be visible for TC09")
    public void theRelatedSearchResultsShouldBeVisibleForTC09() {
        Assert.assertTrue(productsPage.areSearchResultsVisible());
    }

    // TC18

    @Then("the categories sidebar should be visible for TC18")
    public void theCategoriesSidebarShouldBeVisibleForTC18() {
        productsPage = new ProductsPage(BaseTest.driver);
        Assert.assertTrue(productsPage.areCategoriesVisible());
    }

    @When("the user clicks Women category for TC18")
    public void theUserClicksWomenCategoryForTC18() {
        productsPage.clickWomenCategory();
    }

    @When("the user clicks Dress subcategory for TC18")
    public void theUserClicksDressSubcategoryForTC18() {
        productsPage.clickDressSubcategory();
    }

    @Then("the Women Dress category page should be visible")
    public void theWomenDressCategoryPageShouldBeVisible() {
        Assert.assertTrue(productsPage.isWomenDressCategoryPageVisible());
    }

    @When("the user clicks Men category for TC18")
    public void theUserClicksMenCategoryForTC18() {
        productsPage.clickMenCategory();
    }

    @When("the user clicks Jeans subcategory for TC18")
    public void theUserClicksJeansSubcategoryForTC18() {
        productsPage.clickJeansSubcategory();
    }

    @Then("the Men Jeans category page should be visible")
    public void theMenJeansCategoryPageShouldBeVisible() {
        Assert.assertTrue(productsPage.isMenJeansCategoryPageVisible());
    }

    // TC19

    @Then("the brands list should be visible for TC19")
    public void theBrandsListShouldBeVisibleForTC19() {
        productsPage = new ProductsPage(BaseTest.driver);
        Assert.assertTrue(productsPage.areBrandsVisible());
    }

    @When("the user clicks brand {string} for TC19")
    public void theUserClicksBrandForTC19(String brandName) {
        productsPage.clickBrand(brandName);
    }

    @Then("the {string} brand products page should be visible for TC19")
    public void theBrandProductsPageShouldBeVisibleForTC19(String brandName) {
        Assert.assertTrue(
            productsPage.isBrandProductsPageVisible(brandName)
        );
    }

    // TC21

    @When("the user clicks Products for TC21")
    public void theUserClicksProductsForTC21() {
        productsPage = new ProductsPage(BaseTest.driver);

        WebElement productsButton = BaseTest.driver.findElement(
            By.cssSelector("a[href='/products']")
        );

        ((JavascriptExecutor) BaseTest.driver).executeScript(
            "arguments[0].click();", productsButton
        );
    }

    @Then("the All Products page should be visible for TC21")
    public void theAllProductsPageShouldBeVisibleForTC21() {
        Assert.assertTrue(productsPage.isAllProductsPageVisible());
    }

    @When("the user views a product for TC21")
    public void theUserViewsAProductForTC21() {
        productsPage.clickFirstViewProduct();
    }

    @Then("the Write Your Review section should be visible")
    public void theWriteYourReviewSectionShouldBeVisible() {
        Assert.assertTrue(productsPage.isWriteYourReviewVisible());
    }

    @When("the user enters review details")
    public void theUserEntersReviewDetails() {
        productsPage.enterReviewDetails(
            "Moustafa",
            "moustafa.test@example.com",
            "This is a great product. I really like it."
        );
    }

    @When("the user submits the review")
    public void theUserSubmitsTheReview() {
        productsPage.submitReview();
    }

    @Then("the review success message should be visible")
    public void theReviewSuccessMessageShouldBeVisible() {
        Assert.assertTrue(
            productsPage.isReviewSuccessMessageVisible()
        );
    }
}
