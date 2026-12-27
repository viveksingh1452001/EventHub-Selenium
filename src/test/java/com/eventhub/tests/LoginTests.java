package com.eventhub.tests;

import com.eventhub.base.BaseTest;
import com.eventhub.factory.DriverFactory;
import com.eventhub.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {
    private LoginPage openLoginPage(){
        LoginPage page = new LoginPage(DriverFactory.getDriver());
        page.goTo();
        return page;
    }

    @Test(groups={"negative","regression"})
    public void verifyInvalidEmailToast(){
       LoginPage page = openLoginPage();
       page.loginUser("wer@gmail.com","Test@123");
        Assert.assertEquals(page.getEmailToastError(),"Invalid email or password");
    }

    @Test(groups={"negative","regression"})
    public void verifyInvalidPasswordToast(){
        LoginPage page = openLoginPage();
        page.loginUser("gg@gmail.com","Test@123");
        Assert.assertEquals(page.getPasswordToastError(),"Invalid email or password");
    }

    @Test(groups={"negative","regression"})
    public void verifyEmptyEmail(){
        LoginPage page = openLoginPage();
        page.loginUser("","Test@123");
        Assert.assertEquals(page.getEmailError(),"Enter a valid email");
    }

    @Test(groups={"negative","regression"})
    public void verifyEmptyPassword(){
        LoginPage page = openLoginPage();
        page.loginUser("wer@gmail.com","");
        Assert.assertEquals(page.getPasswordError(),"Password must be at least 6 characters");
    }

    @Test(groups={"negative","regression"})
    public void verifyEmptyLoginForm(){
        LoginPage page = openLoginPage();
        page.clickLogIn();
        Assert.assertEquals(page.getEmailError(),"Enter a valid email");
        Assert.assertEquals(page.getPasswordError(),"Password must be at least 6 characters");
    }

    @Test(groups={"negative","boundary", "regression"})
    public void verifyMinimumPasswordLength(){
        LoginPage page = openLoginPage();
        page.loginUser("gg@gmail.com","Test@");
        Assert.assertEquals(page.getPasswordError(),"Password must be at least 6 characters");
    }

    @Test(groups={"ui","regression"})
    public void verifyPasswordMasking(){
        LoginPage page = openLoginPage();
        page.enterPassword("Test@123");
        Assert.assertTrue(page.isPassswordMasked(),"Password is not masked");
    }

    @Test(groups={"smoke","regression"})
    public void verifyRegisterNavigation(){
        LoginPage page = openLoginPage();
        page.clickRegister();
        Assert.assertTrue(page.isRegistrationPageDisplayed(),"Registration page is not displayed");
    }
}
