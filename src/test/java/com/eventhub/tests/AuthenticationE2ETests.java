package com.eventhub.tests;

import com.eventhub.base.BaseTest;
import com.eventhub.dataproviders.TestDataProvider;
import com.eventhub.factory.DriverFactory;
import com.eventhub.models.RegistrationData;
import com.eventhub.pages.HomePage;
import com.eventhub.pages.LoginPage;
import com.eventhub.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthenticationE2ETests extends BaseTest {

    //-------------------------------Verify Authentication-------------------------------------------------------
    @Test(dataProvider = "validRegistrationData", dataProviderClass = TestDataProvider.class,groups={"endtoend","integration","regression"})
    public void verifyCompleteAuthenticationFlow(RegistrationData data){
        RegistrationPage page = new RegistrationPage(DriverFactory.getDriver());
        page.goTo();
        page.registerUser(data.email(), data.password(), data.confirmPassword());
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        Assert.assertTrue(homePage.isUserLoggedIn(),"Login failed");
        homePage.logout();
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        Assert.assertTrue(loginPage.isLoginPagedisplayed(),"logout failed");
        loginPage.loginUser(data.email(), data.password());
        Assert.assertTrue(homePage.isUserLoggedIn(),"login failed");
        homePage.logout();
        Assert.assertTrue(loginPage.isLoginPagedisplayed(),"logout failed");
    }


}
