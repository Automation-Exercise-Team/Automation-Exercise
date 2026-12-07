package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private void removeAds() {
        ((JavascriptExecutor) driver).executeScript(
            "document.querySelectorAll('iframe[id^=\"aswift\"], iframe[id^=\"google_ads\"], " +
            "ins.adsbygoogle, .google-auto-placed').forEach(function(e){ e.remove(); });"
        );
    }

    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();", element
        );
    }

    // TC08

    public void openProductsPage() {
        driver.get("https://automationexercise.com/products");
    }

    public boolean isAllProductsPageVisible() {
        try {
            WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".features_items .title")
                )
            );
            return title.getText().trim().equalsIgnoreCase("All Products");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean areProductsVisible() {
        return !driver.findElements(
            By.cssSelector(".features_items .single-products")
        ).isEmpty();
    }

    public void clickFirstViewProduct() {
        removeAds();

        WebElement firstProduct = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.cssSelector(".features_items .choose a[href*='/product_details/']")
            )
        );

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block: 'center'});", firstProduct
        );

        removeAds();
        jsClick(firstProduct);
    }

    public boolean isProductDetailsVisible() {
        WebElement details = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".product-information")
            )
        );

        String detailsText = details.getText();

        return details.findElement(By.tagName("h2")).getText().trim().length() > 0
            && detailsText.contains("Category:")
            && detailsText.contains("Rs.")
            && detailsText.contains("Availability:")
            && detailsText.contains("Condition:")
            && detailsText.contains("Brand:");
    }

    // TC09

    public void searchProduct(String productName) {
        removeAds();

        WebElement searchBox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("search_product")
            )
        );

        searchBox.clear();
        searchBox.sendKeys(productName);

        WebElement searchButton = driver.findElement(By.id("submit_search"));
        jsClick(searchButton);
    }

    public boolean isSearchedProductsTitleVisible() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".features_items h2.title")
            )
        ).getText().equalsIgnoreCase("Searched Products");
    }

    public boolean areSearchResultsVisible() {
        return !driver.findElements(
            By.cssSelector(".features_items .single-products")
        ).isEmpty();
    }

    // TC18

    public boolean areCategoriesVisible() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".left-sidebar #accordian")
            )
        ).isDisplayed();
    }

    public void clickWomenCategory() {
        removeAds();

        WebElement women = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='#Women']")
            )
        );

        jsClick(women);
    }

    public void clickDressSubcategory() {
        WebElement dress = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='/category_products/1']")
            )
        );

        jsClick(dress);
    }

    public boolean isWomenDressCategoryPageVisible() {
        try {
            wait.until(
                ExpectedConditions.urlContains("/category_products/1")
            );

            return !driver.findElements(
                By.cssSelector(".features_items .single-products")
            ).isEmpty();

        } catch (Exception e) {
            return false;
        }
    }

    public void clickMenCategory() {
        removeAds();

        WebElement men = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='#Men']")
            )
        );

        jsClick(men);
    }

    public void clickJeansSubcategory() {
        WebElement jeans = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(normalize-space(), 'Jeans')]")
            )
        );

        jsClick(jeans);
    }

    public boolean isMenJeansCategoryPageVisible() {
        try {
            wait.until(
                ExpectedConditions.urlContains("/category_products/")
            );

            return !driver.findElements(
                By.cssSelector(".features_items .single-products")
            ).isEmpty();

        } catch (Exception e) {
            return false;
        }
    }

    // TC19

    public boolean areBrandsVisible() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".brands-name")
            )
        ).isDisplayed();
    }

    public void clickBrand(String brandName) {
        removeAds();

        WebElement brand = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath(
                    "//div[contains(@class,'brands-name')]//a[contains(normalize-space(.), '"
                    + brandName + "')]"
                )
            )
        );

        jsClick(brand);
    }

    public boolean isBrandProductsPageVisible(String brandName) {
        try {
            wait.until(
                ExpectedConditions.urlContains("/brand_products/")
            );

            WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".features_items h2.title")
                )
            );

            return title.getText().contains(brandName)
                && areProductsVisible();

        } catch (Exception e) {
            return false;
        }
    }

    // TC21 - Add Review on Product

    public boolean isWriteYourReviewVisible() {
        try {
            WebElement reviewTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(normalize-space(), 'Write Your Review')]")
                )
            );

            return reviewTitle.isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    public void enterReviewDetails(
        String name,
        String email,
        String review
    ) {
        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("name")
            )
        );

        WebElement emailField = driver.findElement(By.id("email"));
        WebElement reviewField = driver.findElement(By.id("review"));

        nameField.sendKeys(name);
        emailField.sendKeys(email);
        reviewField.sendKeys(review);
    }

    public void submitReview() {
        WebElement submitButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("button-review")
            )
        );

        jsClick(submitButton);
    }

    public boolean isReviewSuccessMessageVisible() {
        try {
            WebElement successMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".alert-success")
                )
            );

            return successMessage.getText().contains(
                "Thank you for your review."
            );

        } catch (Exception e) {
            return false;
        }
    }
}
