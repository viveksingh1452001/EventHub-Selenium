package com.eventhub.factory;

import com.eventhub.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initializeDriver(String browserName){
        String browser = System.getProperty("browser");

        if (browser == null || browser.isBlank()) {

            browser = (browserName == null || browserName.isBlank())
                    ? ConfigReader.getProperty("browser")
                    : browserName;
        }
        boolean headless = Boolean.parseBoolean(ConfigReader.getProperty("headless"));
        switch(browser.toLowerCase().trim()){

            case "chrome":
                ChromeOptions options = new ChromeOptions();
                if(headless==true){
                    options.addArguments("--headless");
                }
                driver.set(new ChromeDriver(options));
                break;

            case "firefox":
                FirefoxOptions options1 = new FirefoxOptions();
                if(headless==true){
                    options1.addArguments("-headless");
                }
                driver.set(new FirefoxDriver(options1));
                break;

            case "edge":
                EdgeOptions options2 = new EdgeOptions();
                if(headless==true){
                    options2.addArguments("--headless");
                }
                driver.set(new EdgeDriver(options2));
                break;

            default:

                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser);
        }
        getDriver().manage().window().maximize();
    }

    public static WebDriver getDriver(){
        return driver.get();
    }

    public static void quitDriver(){
        WebDriver currentDriver = driver.get();
        try {
            if(currentDriver!=null){
                currentDriver.quit();
            }
        }
        finally{
            driver.remove();
        }
    }
}
