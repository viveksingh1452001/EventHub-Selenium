package com.eventhub.pages;

import com.eventhub.base.BasePage;
import com.eventhub.config.ConfigReader;
import com.eventhub.utilities.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {


    public LoginPage(WebDriver driver){
        super(driver);

    }

    @FindBy(id="email")
    private WebElement email;

    @FindBy(id="password")
    private WebElement password;

    @FindBy(id="login-btn")
    private WebElement signInBtn;

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(xpath = "//form//p[normalize-space()='Enter a valid email']")
    private WebElement emailError;

    @FindBy(xpath = "//form//p[normalize-space()='Password must be at least 6 characters']")
    private WebElement passwordError;

    @FindBy(xpath = "//div[@class='pointer-events-auto']//p[text()='Invalid email or password']")
    private WebElement bannerError;



    public void goTo(){
        driver.get(ConfigReader.getProperty("baseUrl")+"/login");
    }

    public void enterEmail(String val){
        enterText(email,val);
    }

    public void enterPassword(String val){
        enterText(password,val);
    }

    public void clickLogIn(){
        click(signInBtn);
    }

    public void loginUser(String emailValue, String passwordValue){
        enterEmail(emailValue);
        enterPassword(passwordValue);
        clickLogIn();
    }

    public void clickRegister(){
        click(registerLink);
    }

    public String getEmailToastError(){
            return getText(bannerError);
    }

    //public String getPasswordToastError(){
//        return getText(bannerError);
//    }

    public String getEmailError(){

        return getText(emailError);

    }

    public String getPasswordError(){
        return getText(passwordError);
    }

    public boolean isPassswordMasked(){
        return "password".equals(getAttribute(password,"type"));
    }

    public boolean isRegistrationPageDisplayed(){
        return verifyUrl("/register");
    }

    public boolean isLoginPagedisplayed(){
        return verifyUrl("/login")&& isVisible(signInBtn );
    }
}
