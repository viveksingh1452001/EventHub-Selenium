package com.eventhub.tests;

import com.eventhub.base.BaseTest;
import com.eventhub.config.ConfigReader;
import com.eventhub.pages.RegistrationPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationTests extends BaseTest {

    @Test
    public void VerifySignInNavigation() throws InterruptedException {
        RegistrationPage registrationPage = new RegistrationPage(getDriver());
        registrationPage.goTo();
        registrationPage.clickSignIn();
        Thread.sleep(5000);
    }
}
