package page;

import drivers.WebDriverFactory;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import util.jsonReader;

import java.time.Duration;

public class LoginPage {

    // ===== URLs =====

    private static final String loginURL =
            "https://www.amazon.eg/ap/signin?openid.pape.max_auth_age=900&openid.return_to=https%3A%2F%2Fwww.amazon.eg%2Fgp%2Fyourstore%2Fhome%3Flanguage%3Den%26path%3D%252Fgp%252Fyourstore%252Fhome%26useRedirectOnSuccess%3D1%26signIn%3D1%26action%3Dsign-out%26ref_%3Dnav_AccountFlyout_top_flyout_signout&language=en&openid.assoc_handle=egflex&openid.mode=checkid_setup&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0";

    // ===== Test Data =====

    private static final jsonReader loginData = new jsonReader("loginData");

    protected static final String USER_PHONE = loginData.getJsonReader("$.validData.validNumber");

    protected static final String USER_PASSWORD = loginData.getJsonReader("$.validData.validPass");

    protected static final String NowAccount = loginData.getJsonReader("$.validData.NowAccount");

    protected static final String InvalidEmail=loginData.getJsonReader("$.invalidData.InvalidEmail");
    protected static final String InvalidPhone=loginData.getJsonReader("$.invalidData.InvalidPhoneNumber");
   protected  static final String EmailCaseSensitivity =loginData.getJsonReader("$.validData.EmailCaseSensitivity");
    protected static final String invalidPass=loginData.getJsonReader("$.invalidData.invalidPass");

   // ===== Variables =====

    protected WebDriver driver;
    protected WebDriverWait wait;

    // ─── Locators ────────────────────────────────────────────────────────────

    public static By Email_input = By.id("ap_email_login");
    public static By Password_input = By.id("ap_password");
    public static By login_button = By.cssSelector("span > input");
    public static  By Sign_in = By.id("signInSubmit");
    public static  By forgotPassword =By.id("auth-fpp-link-bottom");
    public static By mPasswordAssistance = By.xpath("//*[@name=\"forgotPassword\"]//h1");
    public static  By ConditionsOfUseLink =By.xpath("//p[@class=\"a-spacing-top-medium a-size-small legal-text\"]//a[1]");
    public static By ConditionsOfUseHeader = By.xpath("//*[@class=\"help-content\"]//h1");
    public static By privacyNoticeLink =By.xpath("//p[@class=\"a-spacing-top-medium a-size-small legal-text\"]//a[2]");
    public static By privacyNoticeHeader = By.xpath("//*[@class=\"help-content\"]//h1");
    public static By accountMenu= By.id("nav-hamburger-menu");
    public static By signOut = By.xpath("//a[text()='Sign Out']");
    public static By mSignIn =By.xpath("//*[@class=\"a-section a-spacing-none\"]//h1");
    public static By PasswordScreen = By.xpath("//label[@class=\"a-form-label\"]");
    //Error Messages=================================================================
    public static By EmptyEmailError = By.xpath("//*[@id=\"empty-claim-alert\"]/div/div");
    public static By InvalidEmailError = By.xpath("//*[@id=\"invalid-email-alert\"]/div/div");
    public static By InvalidPhoneNumberError = By.xpath("//*[@id=\"invalid-phone-alert\"]/div/div");
    public static   By UnregisteredEmailError = By.xpath("//*[@id=\"intent-confirmation-container\"]/h1");
    public static  By EmptyPasswordError = By.xpath("//*[@id=\"auth-password-missing-alert\"]/div/div");
    public static   By InvalidPasswordError = By.xpath("//*[@id=\"auth-error-message-box\"]/div/div");

    public static By SuccessfulLogin = By.id("nav-link-accountList-nav-line-1");

    // ─── Expected Messages ───────────────────────────────────────────────────

    public static final String EMPTY_EMAIL_MSG = "Enter your mobile number or email";
    public static final String INVALID_EMAIL_MSG = "Invalid email address";
    public static final String INVALID_PHONE_MSG = "Invalid mobile number";
    public static final String UNREGISTERED_EMAIL_MSG = "Looks like you're new to Amazon";
    public static final String EMPTY_PASSWORD_MSG = "Enter your password";
    public static final String INVALID_PASSWORD_MSG = "Your password is incorrect";
    public static final String CONDITIONS_OF_USE_HEADER = "Conditions of Use & Sale";
    public static final String PRIVACY_NOTICE_HEADER = "Amazon Privacy Notice";
    public static final String PASSWORD_LABEL = "Password";
    public static final String PASSWORD_ASSISTANCE_HEADER = "Password assistance";
    public static final String SIGN_IN_HEADER = "Sign in or create account";


    // ===== Setup =====

    @BeforeMethod
    @Step("Launch the browser and open the Amazon login page")
    public void setUp() {
        driver = WebDriverFactory.initDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30)
        );
        driver.get(loginURL);
    }

    // ===== Teardown =====

    @AfterMethod(alwaysRun = true)
    @Step("Close the browser")
    public void closeBrowser() {

        WebDriverFactory.quitDriver();
    }

    // ===== Methods  =====

    @Step("Enter email or phone: {email}")
    protected void loginInput(String email) {

        driver.findElement(Email_input).sendKeys(email);

        driver.findElement(login_button).click();
    }

    @Step("Enter the password")
    protected void enterPassword(@Param(excluded = true) String password) {

        driver.findElement(Password_input).sendKeys(password);
    }

    @Step("Click on Sign in button")
    protected void clickSignIn() {

        driver.findElement(Sign_in).click();
    }

    @Step("Click on Conditions of Use link")
    protected void clickConditionsOfUseLink() {

        driver.findElement(ConditionsOfUseLink).click();
    }

    @Step("Click on Privacy Notice link")
    protected void clickPrivacyNoticeLink() {

        driver.findElement(privacyNoticeLink).click();
    }

    @Step("Click on Forgot password link")
    protected void clickForgotPasswordLink() {

        driver.findElement(forgotPassword).click();
    }

    @Step("Open the account menu")
    protected void openAccountMenu() {

        driver.findElement(accountMenu).click();
    }

    @Step("Click on Sign Out")
    protected void clickSignOut() {

        wait.until(ExpectedConditions.elementToBeClickable(signOut)).click();
    }

    @Step("Enter the phone number and go to the password page")
    protected void navigateToPasswordPage() {

        loginInput(USER_PHONE);
    }

    @Step("Login with valid credentials")
    protected void performSuccessfulLogin() {

        navigateToPasswordPage();

        enterPassword(USER_PASSWORD);

        clickSignIn();
    }

    // ─── Assertions ──────────────────────────────────────────────────────────

    /** Waits for the element, then asserts it is displayed and its text equals the expected text. */
    @Step("Verify text of {locator} equals '{expectedText}'")
    public static void assertTextEquals(@Param(excluded = true) WebDriverWait wait, By locator, String expectedText) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        Assert.assertTrue(element.isDisplayed(),
                "Element is not displayed: " + locator);

        Assert.assertEquals(element.getText(), expectedText,
                "Text is not as expected for: " + locator);
    }

    /** Waits for the element, then asserts its text contains every given part. */
    @Step("Verify text of {locator} contains {parts}")
    public static void assertTextContains(@Param(excluded = true) WebDriverWait wait, By locator, String... parts) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        for (String part : parts) {
            Assert.assertTrue(element.getText().contains(part),
                    "Text does not contain \"" + part + "\" for: " + locator);
        }
    }
}
