package com.pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {

    public Login(WebDriver driver){
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "username")
    private WebElement username;

    @FindBy(id = "password")
    private WebElement password;

    @FindBy(id = "login")
    private WebElement login;

    @FindBy(linkText = "Forgot Password?")
    private WebElement ForgotPasswordLink;

    @FindBy(linkText = "New User Register Here")
    private WebElement NewUserRegisterLink;


    public WebElement getUsername() {

        return username;
    }

    public WebElement getPassword() {

        return password;
    }

    public WebElement getLogin() {

        return login;
    }

    public WebElement getForgotPasswordLink() {

        return ForgotPasswordLink;
    }

    public WebElement getNewUserRegisterLink() {

        return NewUserRegisterLink;
    }
}
