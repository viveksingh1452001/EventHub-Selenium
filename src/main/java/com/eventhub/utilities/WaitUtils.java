package com.eventhub.utilities;

import com.eventhub.config.ConfigReader;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class WaitUtils {
    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver){
        int timeOut = Integer.parseInt(ConfigReader.getProperty("explicitWait"));
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
    }

    public WebElement waitForVisibility(WebElement ele){
        return wait.until(ExpectedConditions.visibilityOf(ele));
    }

    public void waitForClickability(WebElement ele){
        wait.until(d->{
            try{
                if(ele.isDisplayed() && ele.isEnabled()){
                    ele.click();
                    return true;
                }
                return false;
            }catch (ElementClickInterceptedException e){
                return false;
            }
        });
    }

    public boolean waitForUrl(String url){
        try {
            return wait.until(ExpectedConditions.urlContains(url));
        }
        catch (TimeoutException e){
            return false;
        }
    }

    public static void waitForPath(WebDriver driver, String path){
        WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(10));
        wait1.until(d-> URI.create(d.getCurrentUrl()).getPath().equals(path));
    }

    public List<WebElement> waitForElements(List<WebElement>elements){
        return wait.until(d->{
            List<WebElement> currentList = new ArrayList<>(elements);
            return currentList.isEmpty()?null:currentList;
        });
    }
}
