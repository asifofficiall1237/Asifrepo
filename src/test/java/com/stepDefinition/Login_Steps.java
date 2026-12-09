package com.stepDefinition;

import com.baseclass.BaseClass;
import com.pageObjectModel.Login;
import com.pageObjectModel.Login;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;


public class Login_Steps extends BaseClass {

    private Login login;


    public Login_Steps(){
        super(null);
    }

    @When("the user enters a valid username")
    public void the_user_enters_a_valid_username() {
        launchBrowser("chrome");
        openUrl("https://adactinhotelapp.com/");
        login = new Login(driver);
        login.getUsername().sendKeys("masif1118");

    }

    @When("the user enters a valid password")
    public void the_user_enters_a_valid_password() {
        login.getPassword().sendKeys("EMBMEO");


    }
    @When("the user clicks the Login button")
    public void the_user_clicks_the_login_button() {
        login.getLogin().click();

    }
    @When("the user clicks Forgot Password")
    public void the_user_clicks_forgot_password(){
        login.getForgotPasswordLink().click();
    }

    @When("the user create new login")
    public void the_user_create_new_login(){
        login.getNewUserRegisterLink().click();
    }
}