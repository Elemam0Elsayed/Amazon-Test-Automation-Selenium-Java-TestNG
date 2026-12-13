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

public class RegPage {

    // ===== URLs =====

    private static final String regURL =
            "https://www.amazon.eg/-/en/ap/register?openid.return_to=https%3A%2F%2Fwww.amazon.eg%2Fs%2F%3F_encoding%3DUTF8%26adgrpid%3D190660480051%26hvadid%3D772656707212%26hvdev%3Dc%26hvdvcmdl%3D%26hvlocint%3D%26hvlocphy%3D9112500%26hvnetw%3Dg%26hvpone%3D%26hvpos%3D%26hvptwo%3D%26hvqmt%3De%26hvrand%3D7552809043687438887%26hvtargid%3Dkwd-10573980%26hydadcr%3D28201_2360448%26ie%3DUTF8%26index%3Daps%26keywords%3Damazon%26language%3Dar_AE%26mcid%3Dcf678a1eb6c03c73b03e5db2033f993d%26ref%3Dpd_sl_7q4llg11iy_e%26tag%3Dtxtgostddear-21%26ref_%3Dnav_newcust&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=egflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0";

    // ===== Test Data =====

    private static final jsonReader regData = new jsonReader("regData");

    protected static final String NEW_EMAIL = regData.getJsonReader("$.validData.newEmail");
    protected static final String EXISTING_PHONE = regData.getJsonReader("$.validData.existingPhone");
    protected static final String VALID_NAME = regData.getJsonReader("$.validData.name");
    protected static final String VALID_PHONE = regData.getJsonReader("$.validData.phone");
    protected static final String VALID_PASSWORD = regData.getJsonReader("$.validData.password");

    protected static final String INVALID_EMAIL = regData.getJsonReader("$.invalidData.invalidEmail");
    protected static final String INVALID_PHONE = regData.getJsonReader("$.invalidData.invalidPhone");
    protected static final String INVALID_PHONE_FORMAT = regData.getJsonReader("$.invalidData.invalidPhoneFormat");
    protected static final String SHORT_PASSWORD = regData.getJsonReader("$.invalidData.shortPassword");
    protected static final String MISMATCH_PASSWORD = regData.getJsonReader("$.invalidData.mismatchPassword");

    // ===== Variables =====

    protected WebDriver driver;
    protected WebDriverWait wait;

    // ─── Locators ────────────────────────────────────────────────────────────

    public static By emailInput = By.id("ap_email_login");
    public static By buttonInput = By.className("a-button-input");
    public static By buttonCreate = By.className("a-button-input");
    public static By NumberInput = By.id("ap_phone_number");
    public static By userName = By.id("ap_customer_name");
    public static By Password = By.id("ap_password");
    public static By confPassword = By.id("ap_password_check");
    public static By continueButton = By.id("continue");

    // Error message locators
    public static By emptyEmailError = By.xpath("//*[@id='empty-claim-alert']/div/div");
    public static By invalidEmailError = By.xpath("//*[@id='invalid-email-alert']/div/div");
    public static By invalidNumberError = By.xpath("//*[@id=\"invalid-phone-alert\"]/div/div");
    public static By ExistingEmailError = By.xpath("//*[@class=\"a-box-inner a-padding-extra-large\"]//h1");
    public static By EmptyNameError = By.xpath("//*[@id=\"ap_customer_name_context_message_section\"]/div/div/div");
    public static By EmptyNumberError = By.xpath("//*[@id=\"ap_phone_number_context_message_section\"]/div/div/div");
    public static By invalidNumberFormatError = By.xpath("//*[@id='auth-phoneNumber-invalid-phone-alert']/div/div");
    public static By EmptyPasswordError = By.xpath("//*[@id=\"auth-password-missing-alert\"]/div/div");
    public static By invalidPasswordError = By.xpath("//*[@id=\"auth-password-invalid-password-alert\"]/div/div");
    public static By EmptyConfPasswordError = By.xpath("//*[@id=\"auth-passwordCheck-missing-alert\"]/div/div");
    public static By PasswordMismatchError = By.xpath("//*[@id=\"auth-password-mismatch-alert\"]/div/div");
    public static By validEmailMassage = By.xpath("//*[@id=\"intent-confirmation-container\"]/h1");

    // ─── Expected Messages ───────────────────────────────────────────────────

    public static final String EMPTY_EMAIL_MSG = "Enter your mobile number or email";
    public static final String INVALID_EMAIL_MSG = "Invalid email address";
    public static final String INVALID_PHONE_MSG = "Invalid mobile number";
    public static final String EXISTING_ACCOUNT_MSG = "Sign in";
    public static final String EMPTY_NAME_MSG = "Enter your name";
    public static final String EMPTY_PHONE_MSG = "Enter mobile number";
    public static final String EMPTY_PASSWORD_MSG = "Enter your password";
    public static final String SHORT_PASSWORD_MSG = "Passwords must be at least 6 characters.";
    public static final String EMPTY_CONF_PASSWORD_MSG = "Type your password again";
    public static final String PASSWORD_MISMATCH_MSG = "Passwords must match";
    public static final String NEW_TO_AMAZON_MSG = "Looks like you're new to Amazon";

    // ===== Setup =====

    @BeforeMethod
    @Step("Launch the browser and open the registration page")
    public void setUp() {
        driver = WebDriverFactory.initDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get(regURL);
    }

    // ===== Teardown =====

//    @AfterMethod(alwaysRun = true)
//    @Step("Close the browser")
//    public void closeBrowser() {
//        WebDriverFactory.quitDriver();
//    }

    // ===== Methods =====

    @Step("Enter email or phone: {email}")
    protected void enterEmailAndContinue(String email) {

        driver.findElement(emailInput).sendKeys(email);

        driver.findElement(buttonInput).click();
    }

    @Step("Go to the registration form (step 2)")
    protected void goToRegistrationStep2() {

        driver.findElement(emailInput).sendKeys(NEW_EMAIL);

        driver.findElement(continueButton).click();

        wait.until(ExpectedConditions.elementToBeClickable(buttonCreate)).click();
    }

    @Step("Fill the registration form: phone '{phone}', name '{name}'")
    protected void fillRegistrationStep2(String phone,
                                         String name,
                                         @Param(excluded = true) String password,
                                         @Param(excluded = true) String confirmPassword) {

        driver.findElement(NumberInput).sendKeys(phone);
        driver.findElement(userName).sendKeys(name);
        driver.findElement(Password).sendKeys(password);
        driver.findElement(confPassword).sendKeys(confirmPassword);

        driver.findElement(continueButton).click();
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
}