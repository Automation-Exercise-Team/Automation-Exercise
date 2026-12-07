package pages;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Open the home page
    public void openHomePage() {
        driver.get("https://automationexercise.com/");
    }

    // Wait until the product list on the home page is loaded
    public void waitForHomePage() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".features_items")));
    }

    // Remove the Google ad frames that can cover buttons on the practice site
    public void removeAdOverlays() {
        ((JavascriptExecutor) driver).executeScript(
            "document.querySelectorAll(\"iframe[id^='aswift']\").forEach(function(f){ f.remove(); });");
    }

    // Click an element with JavaScript, so an overlay cannot block the click
    public void clickWithJs(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    // Add product 1 to the cart and close the confirmation popup
    public void addFirstProductToCart() {
        waitForHomePage();
        removeAdOverlays();
        clickWithJs(By.cssSelector("a.add-to-cart[data-product-id='1']"));
        clickWithJs(By.cssSelector("button.close-modal"));
    }

    // Open the cart from the header
    public void openCartPage() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("a[href='/view_cart']"))).click();
    }

    // Click Proceed To Checkout on the cart page
    public void clickProceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("a.check_out"))).click();
    }

    // Guest checkout shows a popup. Click Register / Login in it
    public void clickRegisterLoginInPopup() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[contains(@class,'modal-content')]//a[@href='/login']"))).click();
    }

    // Click Continue on the 'Account Created' page
    public void clickContinueAfterAccountCreated() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("a[data-qa='continue-button']"))).click();
    }

    // Tick the newsletter and special offers checkboxes (used during signup)
    public void selectNewsletterAndOptinWithJs() {
        removeAdOverlays();
        clickWithJs(By.id("newsletter"));
        clickWithJs(By.id("optin"));
    }

    // Check that the 'Logged in as' text is visible in the header
    public boolean isLoggedInVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//a[contains(text(),'Logged in as')]"))).isDisplayed();
    }

    // Check that the delivery and billing address boxes are shown
    public boolean isAddressDetailsVisible() {
        boolean delivery = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("address_delivery"))).isDisplayed();
        boolean billing = driver.findElement(By.id("address_invoice")).isDisplayed();
        return delivery && billing;
    }

    // Get the text of the delivery address box
    public String getDeliveryAddressText() {
        return driver.findElement(By.id("address_delivery")).getText();
    }

    // Get the text of the billing address box
    public String getBillingAddressText() {
        return driver.findElement(By.id("address_invoice")).getText();
    }

    // Type a comment in the order comment box
    public void addOrderComment(String comment) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("textarea[name='message']"))).sendKeys(comment);
    }

    // On the checkout page, 'Place Order' opens the payment page
    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("a[href='/payment']"))).click();
    }

    // Fill in the payment form
    public void enterPaymentDetails(String nameOnCard, String cardNumber,
                                    String cvc, String expiryMonth, String expiryYear) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("input[data-qa='name-on-card']"))).sendKeys(nameOnCard);

        driver.findElement(By.cssSelector("input[data-qa='card-number']")).sendKeys(cardNumber);
        driver.findElement(By.cssSelector("input[data-qa='cvc']")).sendKeys(cvc);
        driver.findElement(By.cssSelector("input[data-qa='expiry-month']")).sendKeys(expiryMonth);
        driver.findElement(By.cssSelector("input[data-qa='expiry-year']")).sendKeys(expiryYear);
    }

    // Click 'Pay and Confirm Order'
    public void clickPayAndConfirm() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("button[data-qa='pay-button']"))).click();
    }

    // Check the 'ORDER PLACED!' confirmation text
    public boolean isOrderPlacedVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[contains(text(),'ORDER PLACED!')]"))).isDisplayed();
    }

    // Click 'Download Invoice'
    public void clickDownloadInvoice() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("a[href^='/download_invoice']"))).click();
    }

    // Check that a non-empty invoice file was saved to the Downloads folder after startTimeMillis
    public boolean isInvoiceDownloaded(long startTimeMillis) {
        File downloads = new File(System.getProperty("user.home"), "Downloads");
        long deadline = System.currentTimeMillis() + 20000;

        while (System.currentTimeMillis() < deadline) {
            File[] files = downloads.listFiles((dir, name) ->
                name.startsWith("invoice") && !name.endsWith(".crdownload"));

            if (files != null) {
                for (File file : files) {
                    if (file.lastModified() >= startTimeMillis && file.length() > 0) {
                        return true;
                    }
                }
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return false;
    }

    // Click Delete Account in the header
    public void clickDeleteAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("a[href='/delete_account']"))).click();
    }

    // Check the 'ACCOUNT DELETED!' text (matches by text or by data-qa)
    public boolean isAccountDeletedVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//h2[contains(.,'ACCOUNT DELETED')] | //*[@data-qa='account-deleted']"))).isDisplayed();
    }

	public void selectNewsletterAndOptinWithJs1() {
		// TODO Auto-generated method stub
		
	}
}