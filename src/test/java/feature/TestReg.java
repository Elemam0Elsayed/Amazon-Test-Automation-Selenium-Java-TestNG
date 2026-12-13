package feature;

import org.testng.annotations.Test;
import page.RegPage;

public class TestReg extends RegPage {

    //================ Invalid register ================

    @Test
    public void verifyRegisterWithoutData() {

        enterEmailAndContinue("");

        assertTextEquals(wait, emptyEmailError, EMPTY_EMAIL_MSG);
    }

    @Test
    public void verifyInvalidEmailRegister() {

        enterEmailAndContinue(INVALID_EMAIL);

        assertTextEquals(wait, invalidEmailError, INVALID_EMAIL_MSG);
    }

    @Test
    public void verifyInvalidNumberRegister() {

        enterEmailAndContinue(INVALID_PHONE);

        assertTextEquals(wait, invalidNumberError, INVALID_PHONE_MSG);
    }

    @Test
    public void verifyExistingEmailRegister() {

        enterEmailAndContinue(EXISTING_PHONE);

        assertTextEquals(wait, ExistingEmailError, EXISTING_ACCOUNT_MSG);
    }

    @Test
    public void verifyEmptyNameRegPage2() {

        goToRegistrationStep2();

        fillRegistrationStep2(VALID_PHONE, "", VALID_PASSWORD, VALID_PASSWORD);

        assertTextEquals(wait, EmptyNameError, EMPTY_NAME_MSG);
    }

    @Test
    public void verifyEmptyNumberRegPage2() {

        goToRegistrationStep2();

        fillRegistrationStep2("", VALID_NAME, VALID_PASSWORD, VALID_PASSWORD);

        assertTextEquals(wait, EmptyNumberError, EMPTY_PHONE_MSG);
    }

    @Test
    public void verifyInvalidNumberFormatRegPage2() {

        goToRegistrationStep2();

        fillRegistrationStep2(INVALID_PHONE_FORMAT, VALID_NAME, VALID_PASSWORD, VALID_PASSWORD);

        assertTextEquals(wait, invalidNumberFormatError, INVALID_PHONE_MSG);
    }

    @Test
    public void verifyEmptyPasswordRegPage2() {

        goToRegistrationStep2();

        fillRegistrationStep2(VALID_PHONE, VALID_NAME, "", VALID_PASSWORD);

        assertTextEquals(wait, EmptyPasswordError, EMPTY_PASSWORD_MSG);
    }

    @Test
    public void verifyPasswordLessThan6CharsPage2() {

        goToRegistrationStep2();

        fillRegistrationStep2(VALID_PHONE, VALID_NAME, SHORT_PASSWORD, SHORT_PASSWORD);

        assertTextEquals(wait, invalidPasswordError, SHORT_PASSWORD_MSG);
    }

    @Test
    public void verifyEmptyConfPasswordRegPage2() {

        goToRegistrationStep2();

        fillRegistrationStep2(VALID_PHONE, VALID_NAME, VALID_PASSWORD, "");

        assertTextEquals(wait, EmptyConfPasswordError, EMPTY_CONF_PASSWORD_MSG);
    }

    @Test
    public void PasswordMismatchRegPage2() {

        goToRegistrationStep2();

        fillRegistrationStep2(VALID_PHONE, VALID_NAME, VALID_PASSWORD, MISMATCH_PASSWORD);

        assertTextEquals(wait, PasswordMismatchError, PASSWORD_MISMATCH_MSG);
    }

    //=============== Valid email register ===============

    @Test
    public void validEmailRegister() {

        enterEmailAndContinue(NEW_EMAIL);
        assertTextEquals(wait, validEmailMassage, NEW_TO_AMAZON_MSG);
    }
}