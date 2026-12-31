package com.eventhub.base;

import com.eventhub.utilities.WaitUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
    protected final WebDriver driver;
    protected final WaitUtils wait;

    public BasePage(WebDriver driver){
        this.driver=driver;
        wait =new WaitUtils(driver);
        PageFactory.initElements(driver,this);
    }

    protected void enterText(WebElement ele, String val){
        WebElement field = wait.waitForVisibility(ele);
        field.clear();
        field.sendKeys(val);
    }

    protected void click(WebElement ele){
        wait.waitForVisibility(ele);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior:'instant',block:'center'});", ele);
        wait.waitForClickability(ele);
    }

    public String getText(WebElement ele){
        return wait.waitForVisibility(ele).getText();
    }

    public String getAttribute(WebElement ele, String attribute){
        return wait.waitForVisibility(ele).getDomAttribute(attribute);
    }

    public boolean verifyUrl(String routeName){
        return wait.waitForUrl(routeName);
    }

    public boolean isVisible(WebElement ele){
        return wait.waitForVisibility(ele).isDisplayed();
    }

}
