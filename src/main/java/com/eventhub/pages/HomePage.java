package com.eventhub.pages;

import com.eventhub.base.BasePage;
import com.eventhub.components.NavigationBar;
import com.eventhub.utilities.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.io.IOException;
import java.net.URI;
import java.util.List;

public class HomePage extends BasePage {
    private final NavigationBar navigationBar;
    WaitUtils waitUtils;
    public HomePage(WebDriver driver){
        super(driver);
        navigationBar = new NavigationBar(driver);
        waitUtils = new WaitUtils(driver);
    }

    @FindBy(id="user-email-display")
    private WebElement userEmail;

    @FindBy(id="logout-btn")
    private WebElement logoutBtn;

    @FindBy(xpath = "//nav//span[text()='EventHub']")
    private WebElement heading;

    @FindBy(xpath = "//section//h2[text()='Featured Events']")
    private WebElement featuredEvents;

    @FindBy(xpath = "//article[@id='event-card']")
    private List<WebElement> eventCards;

    @FindBy(xpath = "//a[@href='/events' and contains(normalize-space(),'Browse Events') and not(ancestor::footer)]")
    private WebElement browseEvents;

    @FindBy(xpath = "//a[@href='/bookings' and not (ancestor::nav) and not(ancestor::footer)]")
    private WebElement myBookings;

    @FindBy(xpath = "//a[@href='/events' and contains(normalize-space(),'View all')]")
    private WebElement viewAll;

    @FindBy(xpath = "//a[@href='/events' and contains(normalize-space(),'Explore All Events')]")
    private WebElement exploreAllEvents;


    public NavigationBar navigation(){
        return navigationBar;
    }

    public String getHeading(){
        return getText(heading).trim();
    }

    public boolean isFeaturedEventDisplayed(){
        return isVisible(featuredEvents);
    }

    public int getEventCount(){
        return waitUtils.waitForElements(eventCards).size();
    }

    public void clickBrowseEvents(){
        click(browseEvents);
    }

    public void clickMyBookings(){
        click(myBookings);
    }

    public void clickAllEvents(){
        click(viewAll);
    }

    public void exploreAllEvents(){
        click(exploreAllEvents);
    }

    public String clickFirstBookNow(){
        List<WebElement> cards = waitUtils.waitForElements(eventCards);
        WebElement bookNowBtn = cards.get(0).findElement(By.xpath("//a[@data-testid='book-now-btn']"));
        String expectedPath = URI.create(getAttribute(bookNowBtn,"href")).getPath();
        click(bookNowBtn);
        return expectedPath;
    }

    public boolean isUserLoggedIn(){
        return navigationBar.isUserLoggedIn();
    }

    public void logout(){
        click(logoutBtn);
    }

    public void refreshPage(){
        driver.navigate().refresh();
    }
}
