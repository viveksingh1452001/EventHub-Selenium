package com.eventhub.tests;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FrameworkSetupTest {

    @Test
    public void VerifyFrameworkSetup(){
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://eventhub.rahulshettyacademy.com/register");
            String Title = driver.getTitle();
            System.out.println(Title);
            Assert.assertTrue(Title.contains("EventHub"),"Application title validation failed");
        }
        finally {
            driver.quit();
        }
    }
}
