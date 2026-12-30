package com.eventhub.tests;

import com.eventhub.base.BaseTest;
import com.eventhub.factory.DriverFactory;
import com.eventhub.pages.HomePage;
import com.eventhub.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTests extends BaseTest {

    private HomePage openHomePage(){
        String email = System.getenv("EVENTHUB_TEST_EMAIL");
        String password = System.getenv("EVENTHUB_TEST_PASSWORD");
        Assert.assertTrue(email!=null && !email.isBlank(),"email not configured");
        Assert.assertTrue(password!=null && !password.isBlank(),"password is configured");
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.goTo();
        loginPage.loginUser(email,password);
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        Assert.assertTrue(homePage.isUserLoggedIn(),"login failed");
        return homePage;
    }

    @Test
    public void verifySessionAfterRefresh(){
        HomePage homePage = openHomePage();
        homePage.refreshPage();
        Assert.assertTrue(homePage.isUserLoggedIn(),"loggedout after refreshed");
    }
}
