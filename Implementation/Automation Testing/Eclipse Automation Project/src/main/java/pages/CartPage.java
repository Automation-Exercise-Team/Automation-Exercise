package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private String recommendedProductId;
    private List<String> addedProductIds = new ArrayList<>();

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    private void removeAds() {
        ((JavascriptExecutor) driver).executeScript(
            "document.querySelectorAll('iframe[id^=\"aswift\"], iframe[id^=\"google_ads\"], "
            + "ins.adsbygoogle, .google-auto-placed').forEach(function(e){ e.remove(); });");
    }

    public void openProductsPage() {
        driver.get("https://automationexercise.com/products");
    }

    public void addProductToCart(int productId) {
        removeAds();
        WebElement addButton = driver.findElement(
            By.cssSelector(".productinfo a[data-product-id='" + productId + "']"));
        jsClick(addButton);
    }

    public void clickContinueShopping() {
        WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("#cartModal button.close-modal")));
        jsClick(button);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("cartModal")));
    }

    public void clickViewCart() {
        WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[@id='cartModal']//u[text()='View Cart']")));
        jsClick(link);
    }

    public int getProductsCountInCart() {
        wait.until(ExpectedConditions.urlContains("/view_cart"));
        List<WebElement> rows = driver.findElements(By.cssSelector("tr[id^='product-']"));
        return rows.size();
    }

    // ---------- TC13 ----------

    public void openHomePage() {
        driver.get("https://automationexercise.com");
    }

    public boolean isHomePageVisible() {
        return driver.getTitle().contains("Automation Exercise");
    }

    public void clickViewProduct(int productId) {
        removeAds();
        WebElement link = driver.findElement(
            By.cssSelector("a[href='/product_details/" + productId + "']"));
        jsClick(link);
    }

    public boolean isProductDetailsVisible() {
        return driver.getCurrentUrl().contains("/product_details/");
    }

    public void setQuantity(int quantity) {
        WebElement qty = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("quantity")));
        qty.clear();
        qty.sendKeys(String.valueOf(quantity));
    }

    public void clickAddToCartOnDetails() {
        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector("button.cart")));
        jsClick(button);
    }

    public int getQuantityInCart() {
        wait.until(ExpectedConditions.urlContains("/view_cart"));
        WebElement qty = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("td.cart_quantity button")));
        return Integer.parseInt(qty.getText().trim());
    }

    // ---------- TC17 ----------

    public void removeProductFromCart(int productId) {
        WebElement delete = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector("a.cart_quantity_delete[data-product-id='" + productId + "']")));
        jsClick(delete);
    }

    public boolean isProductRemovedFromCart(int productId) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(
            By.id("product-" + productId)));
    }

    // ---------- TC11 ----------

    public void clickCartLinkInHeader() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector("header a[href='/view_cart']")));
        jsClick(link);
    }

    public boolean isCartPageVisible() {
        wait.until(ExpectedConditions.urlContains("/view_cart"));
        return true;
    }

    public void scrollToFooter() {
        ((JavascriptExecutor) driver).executeScript(
            "window.scrollTo(0, document.body.scrollHeight);");
    }

    public boolean isSubscriptionTextVisible() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("footer .single-widget h2")));
        return title.getText().trim().equalsIgnoreCase("Subscription");
    }

    public void subscribeWithEmail(String email) {
        removeAds();
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("susbscribe_email")));
        input.clear();
        input.sendKeys(email);
        jsClick(driver.findElement(By.id("subscribe")));
    }

    public boolean isSubscriptionSuccessMessageVisible() {
        WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("#success-subscribe .alert-success")));
        return msg.getText().contains("successfully subscribed");
    }

    // ---------- TC22 ----------

    public boolean isRecommendedItemsVisible() {
        WebElement title = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector(".recommended_items h2.title")));
        return title.getText().trim().equalsIgnoreCase("recommended items");
    }

    public void addRecommendedProductToCart() {
        WebElement addButton = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector("#recommended-item-carousel .item.active a.add-to-cart")));
        recommendedProductId = addButton.getAttribute("data-product-id");
        jsClick(addButton);
    }

    public boolean isRecommendedProductInCart() {
        wait.until(ExpectedConditions.urlContains("/view_cart"));
        return !driver.findElements(By.id("product-" + recommendedProductId)).isEmpty();
    }

    // ---------- TC20 ----------

    public void clickProductsLinkInHeader() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector("header a[href='/products']")));
        jsClick(link);
    }

    public boolean isAllProductsPageVisible() {
        wait.until(ExpectedConditions.urlContains("/products"));
        wait.until(d -> d.findElement(By.cssSelector(".features_items h2.title"))
            .getText().trim().equalsIgnoreCase("All Products"));
        return true;
    }

    public void searchForProduct(String productName) {
        removeAds();
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("search_product")));
        input.clear();
        input.sendKeys(productName);
        jsClick(driver.findElement(By.id("submit_search")));
    }

    public boolean isSearchedProductsTitleVisible() {
        wait.until(d -> d.findElement(By.cssSelector(".features_items h2.title"))
            .getText().trim().equalsIgnoreCase("Searched Products"));
        return true;
    }

    public boolean areSearchResultsVisible() {
        return !driver.findElements(By.cssSelector(".features_items .single-products")).isEmpty();
    }

    public void addAllSearchedProductsToCart() {
        removeAds();
        addedProductIds.clear();
        List<WebElement> buttons = driver.findElements(
            By.cssSelector(".features_items .productinfo a.add-to-cart"));
        for (WebElement button : buttons) {
            addedProductIds.add(button.getAttribute("data-product-id"));
        }
        for (String id : addedProductIds) {
            WebElement addButton = driver.findElement(
                By.cssSelector(".productinfo a[data-product-id='" + id + "']"));
            jsClick(addButton);
            clickContinueShopping();
        }
    }

    public boolean areSearchedProductsInCart() {
        if (addedProductIds.isEmpty()) {
            return false;
        }
        for (String id : addedProductIds) {
            if (driver.findElements(By.id("product-" + id)).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public void clickSignupLoginLink() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector("header a[href='/login']")));
        jsClick(link);
    }

    public void login(String email, String password) {
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("input[data-qa='login-email']")));
        emailInput.clear();
        emailInput.sendKeys(email);
        WebElement passwordInput = driver.findElement(
            By.cssSelector("input[data-qa='login-password']"));
        passwordInput.clear();
        passwordInput.sendKeys(password);
        jsClick(driver.findElement(By.cssSelector("button[data-qa='login-button']")));
    }

    public boolean isLoggedInAsVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//a[contains(text(),'Logged in as')]"))).isDisplayed();
    }
}