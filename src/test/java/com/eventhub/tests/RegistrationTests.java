package com.eventhub.tests;

import com.eventhub.base.BaseTest;
import com.eventhub.config.ConfigReader;
import com.eventhub.dataproviders.TestDataProvider;
import com.eventhub.factory.DriverFactory;
import com.eventhub.models.RegistrationData;
import com.eventhub.pages.HomePage;
import com.eventhub.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationTests extends BaseTest {

    private RegistrationPage openRegistrationPage(){
        RegistrationPage page = new RegistrationPage(DriverFactory.getDriver());
        page.goTo();
        return page;
    }

    @Test(groups={"smoke","regression"}, dataProvider = "validRegistrationData", dataProviderClass = TestDataProvider.class)
    public void verifySuccessfulRegistration(RegistrationData data){
        RegistrationPage page = openRegistrationPage();
        page.registerUser(data.email(),data.password(),data.password());
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        Assert.assertTrue(homePage.isUserLoggedIn(),"user not loggedIN");
    }

    @Test(groups = {"negative","regression"})
    public void verifyInvalidEmail(){
        RegistrationPage page = openRegistrationPage();
        page.registerUser("Invalidgmai.com", "Test@123", "Test@123");
        Assert.assertEquals(page.getEmailError(),"Enter a valid email","Email validation failed");
    }

    @Test(groups={"negative","regression"})
    public void verifyInvalidPasswordLength(){
        RegistrationPage page = openRegistrationPage();
        page.registerUser("qa@example.com", "Test@12", "Test@12");
        Assert.assertEquals(page.getPasswordError(),"Password does not meet the requirements below","Password validation failed");
    }

    @Test(groups={"negative","regression"})
    public void verifyEmptyRegistration(){
        RegistrationPage page = openRegistrationPage();
        page.clickRegister();
        Assert.assertEquals(page.getEmailError(),"Enter a valid email");
        Assert.assertEquals(page.getPasswordError(),"Password does not meet the requirements below");
    }

    @Test(groups = {"ui","regression"})
    public void verifyPasswordMasking(){
        RegistrationPage page = openRegistrationPage();
        page.enterPassword("Test@123");
        Assert.assertTrue(page.isPasswordMasked(),"Password is not masked");
    }

    @Test(groups={"ui","regression"})
    public void verifyConfirmPasswordMasking(){
        RegistrationPage page = openRegistrationPage();
        page.enterConfirmPassword("Test@123");
        Assert.assertTrue(page.isConfirmPasswordMasked(),"confirmed password is not masked");
    }

    @Test(groups={"smoke","regression"})
    public void verifySignInNavigation(){
        RegistrationPage page = openRegistrationPage();
        page.clickSignIn();
        Assert.assertTrue(page.isLoginPageDisplayed(),"Login page is not displayed");
    }

}
