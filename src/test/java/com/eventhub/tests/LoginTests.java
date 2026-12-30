package com.eventhub.tests;

import com.eventhub.base.BaseTest;
import com.eventhub.dataproviders.TestDataProvider;
import com.eventhub.factory.DriverFactory;
import com.eventhub.models.LoginData;
import com.eventhub.pages.HomePage;
import com.eventhub.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.sql.Driver;

public class LoginTests extends BaseTest {


    private LoginPage openLoginPage(){
        LoginPage page = new LoginPage(DriverFactory.getDriver());
        page.goTo();
        return page;
    }

    //--------------------------------------Successful Login---------------------------------------------
    @Test(groups={"smoke","regression"})
    public void verifySuccessfulLogin(){
        String email = System.getenv("EVENTHUB_TEST_EMAIL");
        String password = System.getenv("EVENTHUB_TEST_PASSWORD");
        LoginPage page = openLoginPage();
        page.loginUser(email,password);
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        Assert.assertTrue(homePage.isUserLoggedIn(),"User login failed");
    }

    //-------------------------------Negative Tests---------------------------------------------------------

    @Test(groups={"negative","regression"}, dataProvider = "invalidCred", dataProviderClass = TestDataProvider.class)
    public void verifyInvalidEmailCredentials(LoginData data){
       LoginPage page = openLoginPage();
       page.loginUser(data.email(),data.password());
        Assert.assertEquals(page.getEmailToastError(),"Invalid email or password");
    }


    @Test(groups={"negative","regression"}, dataProvider = "invalidEmails", dataProviderClass = TestDataProvider.class)
    public void verifyInvalidEmailFormat(LoginData data){
        LoginPage page = openLoginPage();
            page.loginUser(data.email(),data.password());
            Assert.assertEquals(page.getEmailError(),data.expectedError());

    }

    @Test(groups={"negative","regression"})
    public void verifyInvalidPasswordFormat(){
        LoginPage page = openLoginPage();
        page.loginUser("gg@gmail.com","Test@");
        Assert.assertEquals(page.getPasswordError(),"Password must be at least 6 characters");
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

    @Test(groups={"ui","regression"}, dataProvider = "invalidEmails", dataProviderClass =TestDataProvider.class)
    public void verifyPasswordMasking(LoginData data){
        LoginPage page = openLoginPage();
        page.enterPassword(data.password());
        Assert.assertTrue(page.isPassswordMasked(),"Password is not masked");
    }

    @Test(groups={"smoke","regression"})
    public void verifyRegisterNavigation(){
        LoginPage page = openLoginPage();
        page.clickRegister();
        Assert.assertTrue(page.isRegistrationPageDisplayed(),"Registration page is not displayed");
    }

    //-------------------------------Successful logout----------------------------------------------------------
    @Test(groups={"smoke","positive","regression"})
    public void verifySuccessfulLogout(){
        String email = System.getenv("EVENTHUB_TEST_EMAIL");
        String password = System.getenv("EVENTHUB_TEST_PASSWORD");

        Assert.assertTrue(email!=null && !email.isBlank(),"Email not configured in verifySuccessfulLogout");
        Assert.assertTrue(password!=null && !password.isBlank(),"Password not configured in verifySuccessfulLogout");

        LoginPage page = openLoginPage();
        page.loginUser(email,password);
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        Assert.assertTrue(homePage.isUserLoggedIn(),"User not loggedIn");
        homePage.logout();
        Assert.assertTrue(page.isLoginPagedisplayed(),"Logout failed");
    }
}
