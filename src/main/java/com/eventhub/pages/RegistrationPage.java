package com.eventhub.pages;

import com.eventhub.base.BasePage;
import com.eventhub.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage extends BasePage {
    public RegistrationPage(WebDriver driver){
        super(driver);
    }

    @FindBy(id = "register-email")
    private WebElement email;

    @FindBy(id="register-password")
    private WebElement password;

    @FindBy(css="input[placeholder='Repeat your password']")
    private WebElement confirmPassword;

    @FindBy(id="register-btn")
    private WebElement register;

    @FindBy(linkText = "Sign in")
    private WebElement signInLink;

    @FindBy(xpath = "//form//p[normalize-space()='Enter a valid email']")
    private WebElement emailError;

    @FindBy(xpath="//form//p[normalize-space()='Password does not meet the requirements below']")
    private WebElement passwordError;

    public void goTo(){
        driver.get(ConfigReader.getProperty("baseUrl")+"/register");
    }

    public void enterEmail(String emailValue){
        enterText(email,emailValue);
    }

    public void enterPassword(String passwordValue){
        enterText(password, passwordValue);
    }

    public void enterConfirmPassword(String cnfPasswordValue){
        enterText(confirmPassword,cnfPasswordValue);
    }

    public void clickRegister(){
        click(register);
    }

    public void clickSignIn(){
        click(signInLink);
    }

    public void registerUser(String emailValue, String passwordValue, String confirmPasswordValue){
        enterEmail(emailValue);
        enterPassword(passwordValue);
        enterConfirmPassword(confirmPasswordValue);
        clickRegister();
    }

    //--------------------Validations--------------------------------------------->

    public String getEmailError(){
        return getText(emailError);
    }

    public String getPasswordError(){
        return getText(passwordError);
    }

    public boolean isPasswordMasked(){
        return "password".equals(getAttribute(password,"type"));
    }

    public boolean isConfirmPasswordMasked(){
        return "password".equals(getAttribute(confirmPassword,"type"));
    }

    public boolean isLoginPageDisplayed(){
        return verifyUrl("/login");
    }
}
