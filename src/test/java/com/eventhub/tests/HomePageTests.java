package com.eventhub.tests;

import com.eventhub.base.BaseTest;
import com.eventhub.factory.DriverFactory;
import com.eventhub.pages.HomePage;
import com.eventhub.pages.LoginPage;
import com.eventhub.utilities.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.URI;
import java.util.Set;

public class HomePageTests extends BaseTest {

    private HomePage openHomePage(){
//        String email = System.getenv("EVENTHUB_TEST_EMAIL");
//        String password = System.getenv("EVENTHUB_TEST_PASSWORD");
        String email = "Test@gmail.com";
        String password = "Test@123";
        Assert.assertTrue(email!=null && !email.isBlank(),"email not configured");
        Assert.assertTrue(password!=null && !password.isBlank(),"password is configured");
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.goTo();
        loginPage.loginUser(email,password);
        HomePage homePage = new HomePage(DriverFactory.getDriver());
        Assert.assertTrue(homePage.isUserLoggedIn(),"login failed");
        return homePage;
    }

    private void verifyNavigation(String expectedPath){
        WebDriver driver = DriverFactory.getDriver();
        WaitUtils.waitForPath(driver,expectedPath);
        String actualPath = URI.create(driver.getCurrentUrl()).getPath();
        Assert.assertEquals(actualPath,expectedPath,"user navigated to an incorrect path");
    }

    @Test (groups = {"smoke","regression"})
    public void verifyHomePageAccess(){
        HomePage homePage = openHomePage();
        Assert.assertTrue(homePage.isUserLoggedIn(),"User not logged in");
    }

    @Test(groups={"regression"})
    public void verifyHomePageHeading(){
        HomePage homePage = openHomePage();
        Assert.assertEquals(homePage.getHeading(),"EventHub");
    }

    @Test(groups={"smoke", "regression"})
    public void verifyFeaturedEvents(){
        HomePage homePage = openHomePage();
        Assert.assertTrue(homePage.isFeaturedEventDisplayed(),"Featured events not displayed");
    }

    @Test(groups={"regression"})
    public void verifyFeaturedEventsCard(){
        HomePage homePage = openHomePage();
        Assert.assertTrue(homePage.getEventCount()>0,"No event found");
    }

    @Test(groups={"smoke", "regression"})
    public void verifyEventsNavigation(){
        HomePage homePage = openHomePage();
        homePage.navigation().clickEvents();
        verifyNavigation("/events");
    }

    @Test(groups={"regression"})
    public void verifyBrowseEventsNavigation(){
        HomePage homePage = openHomePage();
        homePage.clickBrowseEvents();
        verifyNavigation("/events");
    }

    @Test(groups={"regression"})
    public void verifyViewAllNavigation(){
        HomePage homePage = openHomePage();
        homePage.clickAllEvents();
        verifyNavigation("/events");
    }

    @Test(groups={"regression"})
    public void verifyExploreAllEvents(){
        HomePage homePage = openHomePage();
        homePage.exploreAllEvents();
        verifyNavigation("/events");
    }

    @Test(groups={"regression"})
    public void verifyMyBookingsButtonNavigation(){
        HomePage homePage = openHomePage();
        homePage.clickMyBookings();
        verifyNavigation("/bookings");
    }

    @Test(groups={"smoke","regression"})
    public void verifyMyBookingsNavigation(){
        HomePage homePage = openHomePage();
        homePage.navigation().clickMyBookings();
        verifyNavigation("/bookings");
    }

    @Test(groups={"regression","admin"})
    public void verifyAdminDropdown(){
        HomePage homePage = openHomePage();
        homePage.navigation().clickAdmin();
        Assert.assertTrue(homePage.navigation().isAdminMenuDisplayed(),"Admin menu not displayed");
    }

    @Test(groups={"regression","admin"})
    public void verifyManageEventsNavigation(){
        HomePage homePage = openHomePage();
        homePage.navigation().clickAdmin();
        homePage.navigation().clickManageEvent();
        verifyNavigation("/admin/events");
    }

    @Test(groups={"regression","admin"})
    public void verifyManageBookingsNavigation(){
        HomePage homePage = openHomePage();
        homePage.navigation().clickAdmin();
        homePage.navigation().clickManageBookings();
        verifyNavigation("/admin/bookings");
    }

    @Test(groups={"regression"})
    public void verifyApiDocsNavigation(){
        HomePage homePage = openHomePage();
        homePage.navigation().clickApiDocs();
        WebDriver driver = DriverFactory.getDriver();
        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for(String i: allWindows){
            if(!i.equals(parentWindow)){
                driver.switchTo().window(i);
                break;
            }
        }
        verifyNavigation("/api/docs/");
        driver.switchTo().window(parentWindow);
    }

    @Test(groups={"smoke","regression"})
    public void verifyBookNowNavigation(){
        HomePage homePage = openHomePage();
        String expectedPath = homePage.clickFirstBookNow();
        Assert.assertTrue(expectedPath.startsWith("/events"),"Wrong url");
        verifyNavigation(expectedPath);
    }

    @Test(groups = {"regression"})
    public void verifySessionAfterRefresh(){
        HomePage homePage = openHomePage();
        homePage.refreshPage();
        Assert.assertTrue(homePage.isUserLoggedIn(),"loggedout after refreshed");
        verifyNavigation("/");
    }

    @Test(groups={"smoke", "regression"})
    public void verifyLogOut(){
        HomePage homePage= openHomePage();
        homePage.logout();
        verifyNavigation("/login");
        LoginPage loginPage= new LoginPage(DriverFactory.getDriver());
        Assert.assertTrue(loginPage.isLoginPagedisplayed(),"Login unsccessful");
    }
}
