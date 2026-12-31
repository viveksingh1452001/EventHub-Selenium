package com.eventhub.components;

import com.eventhub.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NavigationBar extends BasePage {

    public NavigationBar(WebDriver driver){
        super(driver);
    }


    @FindBy(id="nav-home")
    private WebElement home;

    @FindBy(id="nav-events")
    private WebElement events;

    @FindBy(id="nav-bookings")
    private WebElement myBookings;

    @FindBy(linkText = "API Docs")
    private WebElement apiDocs;

    @FindBy(xpath = "//nav//button[text()='Admin']")
    private WebElement admin;

    @FindBy(xpath = "//nav//a[text()='Manage Events']")
    private WebElement manageEvents;

    @FindBy(xpath = "//nav//a[text()='Manage Bookings']")
    private WebElement manageBookings;

    @FindBy(id="logout-btn")
    private WebElement logout;

    public void clickHome(){
        click(home);
    }

    public void clickEvents(){
        click(events);
    }

    public void clickMyBookings(){
        click(myBookings);
    }

    public void clickApiDocs(){
        click(apiDocs);
    }

    public void clickAdmin(){
        click(admin);
    }

    public boolean isAdminMenuDisplayed(){
        return isVisible(manageEvents)&& isVisible(manageBookings);
    }

    public void clickManageEvent(){
        click(manageEvents);
    }

    public void clickManageBookings(){
        click(manageBookings);
    }

    public boolean isUserLoggedIn(){
        return isVisible(logout);
    }

    public void clickLogOut(){
        click(logout);
    }
}
