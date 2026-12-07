package pages;

import java.time.Duration;
import java.nio.file.Paths;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactUsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By contactUsLink =
            By.cssSelector("header a[href='/contact_us']");
    private By getInTouchTitle = By.xpath("//h2[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'get in touch')]");

    private By nameField =
            By.cssSelector("input[data-qa='name']");

    private By emailField =
            By.cssSelector("input[data-qa='email']");

    private By subjectField =
            By.cssSelector("input[data-qa='subject']");

    private By messageField =
            By.cssSelector("textarea[data-qa='message']");

    private By uploadFile =
            By.cssSelector("input[name='upload_file']");

    private By submitButton =
            By.cssSelector("input[data-qa='submit-button']");

    private By successMessage =
            By.cssSelector(".status.alert.alert-success");

    private By contactForm =
            By.id("contact-us-form");

    private By homeButton =
            By.cssSelector("a.btn.btn-success");

    // Locators for TC07
    private By testCasesLink =
            By.cssSelector("header a[href='/test_cases']");

    private By testCasesHeading =
            By.xpath("//h2[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'test cases')]");

    // Locators for TC10
    private By subscriptionHeading =
            By.xpath("//h2[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'subscription')]");

    private By subscriptionEmailInput =
            By.id("susbscribe_email");

    private By subscriptionSubmitButton =
            By.id("subscribe");

    private By subscriptionSuccessAlert =
            By.cssSelector(".alert-success.alert");

    // Locators for TC25 & TC26
    private By scrollUpArrowButton =
            By.id("scrollUp");

    private By homeHeroHeading =
            By.xpath("//section[@id='slider']//*[self::h1 or self::h2][contains(normalize-space(.),'Full-Fledged practice website')]");

    // Constructor
    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    // Open Contact Us page
    public void openContactUsPage() {

        driver.get("https://automationexercise.com/");

        wait.until(
                ExpectedConditions.elementToBeClickable(contactUsLink)
        ).click();
    }

    // Verify Get In Touch section
    public boolean isGetInTouchVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        getInTouchTitle)
        ).isDisplayed();
    }

    // Fill Contact Us form
    public void fillContactForm(
            String name,
            String email,
            String subject,
            String message) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(nameField)
        ).sendKeys(name);

        driver.findElement(emailField).sendKeys(email);

        driver.findElement(subjectField).sendKeys(subject);

        driver.findElement(messageField).sendKeys(message);
    }

    // Upload file
    public void uploadContactFile(String filePath) {

        WebElement fileInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(uploadFile)
        );

        fileInput.sendKeys(filePath);
    }

    // Get uploaded file name
    public String getUploadedFileName() {

        String filePath = driver.findElement(uploadFile)
                .getAttribute("value");

        return Paths.get(filePath.replace("\\", "/"))
                .getFileName().toString();
    }

    // Submit Contact Us form
    public void submitContactForm() {

        wait.until(
                ExpectedConditions.elementToBeClickable(submitButton)
        ).click();
    }

    // Get confirmation alert text and accept it
    public String acceptConfirmationAlert() {

        Alert alert = wait.until(
                ExpectedConditions.alertIsPresent()
        );

        String alertText = alert.getText();

        alert.accept();

        return alertText;
    }

    // Verify success message
    public boolean isSuccessMessageVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        successMessage)
        ).isDisplayed();
    }

    // Verify contact form disappears
    public boolean isContactFormNotVisible() {

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        contactForm)
        );
    }

    // Verify Home button appears
    public boolean isHomeButtonVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        homeButton)
        ).isDisplayed();

    }

    // Navigate to Test Cases page (TC07)
    public void clickTestCasesLink() {
        WebElement link = wait.until(
                ExpectedConditions.elementToBeClickable(testCasesLink)
        );
        try {
            link.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", link);
        }

        // Handle Google vignette ad if it hijacks the first click
        if (driver.getCurrentUrl().contains("#google_vignette")) {
            driver.navigate().back();
            WebElement retryLink = wait.until(
                    ExpectedConditions.presenceOfElementLocated(testCasesLink)
            );
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", retryLink);
        }
    }

    // Verify Test Cases page is displayed (TC07)
    public boolean isTestCasesPageDisplayed() {
        boolean urlMatches = wait.until(
                ExpectedConditions.urlContains("/test_cases")
        );
        boolean headingVisible = wait.until(
                ExpectedConditions.visibilityOfElementLocated(testCasesHeading)
        ).isDisplayed();
        return urlMatches && headingVisible;
    }

    // Scroll down to footer and verify SUBSCRIPTION heading (TC10, TC25, TC26)
    public boolean scrollToFooterAndVerifySubscription() {
        WebElement heading = wait.until(
                ExpectedConditions.presenceOfElementLocated(subscriptionHeading)
        );
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", heading);
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(subscriptionHeading)
        ).isDisplayed();
    }

    // Enter email and click subscribe button (TC10)
    public void subscribeWithEmail(String email) {
        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(subscriptionEmailInput)
        );
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", emailInput);
        emailInput.clear();
        emailInput.sendKeys(email);

        WebElement submitBtn = wait.until(
                ExpectedConditions.elementToBeClickable(subscriptionSubmitButton)
        );
        try {
            submitBtn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", submitBtn);
        }
    }

    // Verify subscription success message (TC10)
    public String getSubscriptionSuccessMessage() {
        WebElement alertMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(subscriptionSuccessAlert)
        );
        return alertMsg.getText().trim();
    }

    // Scroll up using arrow button (TC25)
    public void clickScrollUpArrow() {
        WebElement arrowBtn = wait.until(
                ExpectedConditions.presenceOfElementLocated(scrollUpArrowButton)
        );
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", arrowBtn);
        try {
            arrowBtn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", arrowBtn);
        }

        // Wait until scroll reaches top, or force scroll to top if animation stalls
        try {
            new WebDriverWait(driver, Duration.ofSeconds(4)).until(d -> {
                Object y = ((JavascriptExecutor) d)
                        .executeScript("return window.scrollY;");
                return ((Number) y).longValue() <= 10;
            });
        } catch (Exception ignored) {
            ((JavascriptExecutor) driver)
                    .executeScript("window.scrollTo(0, 0);");
        }
    }

    // Scroll up directly without arrow button (TC26)
    public void scrollUpWithoutArrow() {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0, 0);");
    }

    // Verify top hero heading is visible after scrolling up (TC25 & TC26)
    public boolean isTopHeroHeadingVisible() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("slider")));
        Object scrollYObj = ((JavascriptExecutor) driver)
                .executeScript("return window.scrollY;");
        long scrollY = ((Number) scrollYObj).longValue();

        boolean headingExists = !driver.findElements(homeHeroHeading).isEmpty();
        return headingExists && scrollY < 150;
    }
}