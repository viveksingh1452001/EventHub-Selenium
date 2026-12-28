package com.eventhub.pages;

import com.eventhub.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.io.IOException;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver){
        super(driver);
    }

    @FindBy(id="user-email-display")
    private WebElement userEmail;

    @FindBy(id="logout-btn")
    private WebElement logoutBtn;

    public boolean isUserLoggedIn(){
        return isVisible(userEmail);
    }

    public void logout(){
        click(logoutBtn);
    }
}
