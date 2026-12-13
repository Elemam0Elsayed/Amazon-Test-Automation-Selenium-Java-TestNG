package feature;

import page.LoginPage;
import org.testng.annotations.Test;

public class TestLogin extends LoginPage {

    // ===== Invalid Test Cases =====

    @Test
    public void verifyLoginWithEmptyEmail() {

        loginInput("");

        assertTextEquals(wait, EmptyEmailError, EMPTY_EMAIL_MSG);
    }

    @Test
    public void verifyLoginWithInvalidEmail() {

        loginInput(InvalidEmail);

        assertTextEquals(wait, InvalidEmailError, INVALID_EMAIL_MSG);
    }

    @Test
    public void verifyLoginWithInvalidPhoneNumber() {

        loginInput(InvalidPhone);

        assertTextEquals(wait, InvalidPhoneNumberError, INVALID_PHONE_MSG);
    }

    @Test
    public void verifyLoginWithLongPhoneNumber() {

        loginInput(USER_PHONE + "111111111111111111");

        assertTextEquals(wait, InvalidPhoneNumberError, INVALID_PHONE_MSG);
    }

    @Test
    public void verifyLoginWithShortPhoneNumber() {

        loginInput("011111");

        assertTextEquals(wait, InvalidPhoneNumberError, INVALID_PHONE_MSG);
    }

    @Test
    public void verifyLoginWithUnregisteredEmail() {

        loginInput(NowAccount);

        assertTextEquals(wait, UnregisteredEmailError, UNREGISTERED_EMAIL_MSG);
    }

    @Test
    public void verifyLoginWithEmptyPassword() {

        navigateToPasswordPage();

        enterPassword("");

        clickSignIn();

        assertTextEquals(wait, EmptyPasswordError, EMPTY_PASSWORD_MSG);
    }

    @Test
    public void verifyLoginWithInvalidPassword() {

        navigateToPasswordPage();

        enterPassword(invalidPass);

        clickSignIn();

        assertTextEquals(wait, InvalidPasswordError, INVALID_PASSWORD_MSG);
    }

    // ===== Valid Test Cases =====

    @Test
    public void verifyConditionsOfUseLink() {

        clickConditionsOfUseLink();

        assertTextEquals(wait, ConditionsOfUseHeader, CONDITIONS_OF_USE_HEADER);
    }

    @Test
    public void verifyPrivacyNoticeLink() {

        clickPrivacyNoticeLink();

        assertTextEquals(wait, privacyNoticeHeader, PRIVACY_NOTICE_HEADER);
    }

    @Test
    public void verifyLoginPageNavigatesToPasswordScreen() {

        loginInput(USER_PHONE);

        assertTextEquals(wait, PasswordScreen, PASSWORD_LABEL);
    }

    @Test
    public void verifyLoginWithEmailWithSpaces() {

        loginInput("   "+EmailCaseSensitivity+"   ");

        assertTextEquals(wait, UnregisteredEmailError, UNREGISTERED_EMAIL_MSG);
    }

    @Test
    public void verifyLoginWithEmailCaseSensitivity() {

        loginInput(EmailCaseSensitivity);

        assertTextEquals(wait, UnregisteredEmailError, UNREGISTERED_EMAIL_MSG);
    }

    @Test
    public void verifyForgotPasswordLink() {

        navigateToPasswordPage();

        clickForgotPasswordLink();

        assertTextEquals(wait, mPasswordAssistance, PASSWORD_ASSISTANCE_HEADER);
    }

    @Test
    public void verifySuccessfulLogin() {

        performSuccessfulLogin();

        assertTextContains(wait, SuccessfulLogin, "Hello", "Emam");
    }

    @Test
    public void verifyUserCanLogout() {

        performSuccessfulLogin();

        openAccountMenu();

        clickSignOut();

        assertTextEquals(wait, mSignIn, SIGN_IN_HEADER);
    }
}
