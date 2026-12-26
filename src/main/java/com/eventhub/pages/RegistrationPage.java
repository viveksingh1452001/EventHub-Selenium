package com.eventhub.pages;

import com.eventhub.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage {
    private final WebDriver driver;
    WebDriverWait wait;

    public RegistrationPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
        wait = new WebDriverWait(driver,Duration.ofSeconds(5));
    }

    @FindBy(linkText = "Sign in")
    private WebElement signInButton;

    public void goTo(){
        driver.get(ConfigReader.getProperty("baseUrl")+"/register");
    }

    public void clickSignIn(){
         wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
    }
}
