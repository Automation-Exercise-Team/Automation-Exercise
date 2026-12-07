package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AuthenticationPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public AuthenticationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Open Sign up/Login page
    public void openSignupLoginPage() {
        driver.get("https://automationexercise.com/");

        WebElement signupLoginLink = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("header a[href='/login']")
            )
        );

        signupLoginLink.click();
    }

    // Login with email and password
    public void login(String email, String password) {

        WebElement emailField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[data-qa='login-email']")
            )
        );

        emailField.sendKeys(email);

        driver.findElement(
            By.cssSelector("input[data-qa='login-password']")
        ).sendKeys(password);

        driver.findElement(
            By.cssSelector("button[data-qa='login-button']")
        ).click();
    }

    // Get login error message
    public String getLoginErrorMessage() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Your email or password is incorrect!')]")
            )
        ).getText();
    }

    // Click Logout
    public void logout() {
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='/logout']")
            )
        ).click();
    }

    // Check if user is logged in
    public boolean isLoggedIn() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(text(),'Logged in as')]")
            )
        ).isDisplayed();
    }

    // Check if login page is visible
    public boolean isLoginPageVisible() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[data-qa='login-email']")
            )
        ).isDisplayed();
    }

    // Enter new user name and email, then click Sign up
    public void enterSignupDetails(String name, String email) {
        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[data-qa='signup-name']")
            )
        );

        nameField.sendKeys(name);

        WebElement emailField = driver.findElement(
            By.cssSelector("input[data-qa='signup-email']")
        );

        emailField.sendKeys(email);

    }
    // Click Sign up button
    public void clickSignupButton() {
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[data-qa='signup-button']")
            )
        ).click();
    }

    // Check if Account Information form is visible
    public boolean isAccountInformationVisible() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[data-qa='password']")
            )
        ).isDisplayed();
    }
    // Select title Mr. and enter password
    public void fillTitleAndPassword(String password) {
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("input#id_gender1")
            )
        ).click();

        WebElement passwordField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[data-qa='password']")
            )
        );

        passwordField.sendKeys(password);
    }
    // Select date of birth (day, month, year)
    public void selectDateOfBirth(String day, String month, String year) {
        WebElement dayDropdown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("select[data-qa='days']")
            )
        );
        new Select(dayDropdown).selectByValue(day);

        WebElement monthDropdown = driver.findElement(
            By.cssSelector("select[data-qa='months']")
        );
        new Select(monthDropdown).selectByValue(month);

        WebElement yearDropdown = driver.findElement(
            By.cssSelector("select[data-qa='years']")
        );
        new Select(yearDropdown).selectByValue(year);
    }
    // Select newsletter and special offers check boxes
    public void selectCheckboxes() {
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("input#newsletter")
            )
        ).click();

        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("input#optin")
            )
        ).click();
    }
    // Fill name, company and address fields
    public void fillAddressDetails(String firstName, String lastName, String company,
                                   String address, String address2) {
        WebElement firstNameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[data-qa='first_name']")
            )
        );
        firstNameField.sendKeys(firstName);

        driver.findElement(
            By.cssSelector("input[data-qa='last_name']")
        ).sendKeys(lastName);

        driver.findElement(
            By.cssSelector("input[data-qa='company']")
        ).sendKeys(company);

        driver.findElement(
            By.cssSelector("input[data-qa='address']")
        ).sendKeys(address);

        driver.findElement(
            By.cssSelector("input[data-qa='address2']")
        ).sendKeys(address2);
    }
    // Select country and fill state, city, zipcode and mobile number
    public void fillContactDetails(String country, String state, String city,
                                   String zipcode, String mobileNumber) {
        WebElement countryDropdown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("select[data-qa='country']")
            )
        );
        new Select(countryDropdown).selectByValue(country);

        driver.findElement(
            By.cssSelector("input[data-qa='state']")
        ).sendKeys(state);

        driver.findElement(
            By.cssSelector("input[data-qa='city']")
        ).sendKeys(city);

        driver.findElement(
            By.cssSelector("input[data-qa='zipcode']")
        ).sendKeys(zipcode);

        driver.findElement(
            By.cssSelector("input[data-qa='mobile_number']")
        ).sendKeys(mobileNumber);
    }
    // Click Create Account button
    public void clickCreateAccount() {
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[data-qa='create-account']")
            )
        ).click();
    }
    // Check if Account Created message is visible
    public boolean isAccountCreatedVisible() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("h2[data-qa='account-created']")
            )
        ).isDisplayed();
    }
    // Get existing email error message
    public String getExistingEmailErrorMessage() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Email Address already exist!')]")
            )
        ).getText();
    }
}