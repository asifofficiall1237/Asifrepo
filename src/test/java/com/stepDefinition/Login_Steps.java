package com.stepDefinition;

import com.baseclass.BaseClass;
import com.pageObjectModel.Login;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class Login_Steps extends BaseClass {

    private Login login;

    public Login_Steps() {
        super();
    }

    private Login getLoginPage() {

        if (driver == null) {
            launchBrowser("chrome");
            openUrl("https://adactinhotelapp.com/");
        }

        if (login == null) {
            login = new Login(driver);
        }

        return login;
    }

    @When("the user enters a valid username")
    public void the_user_enters_a_valid_username() {

        getLoginPage().getUsername().sendKeys("masif1118");
    }

    @When("the user enters a valid password")
    public void the_user_enters_a_valid_password() {

        getLoginPage().getPassword().sendKeys("EMBMEO");
    }

    @When("the user clicks the Login button")
    public void the_user_clicks_the_login_button() {

        getLoginPage().getLogin().click();
    }

    @Then("the user should be successfully logged in")
    public void the_user_should_be_successfully_logged_in() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        String welcomeText = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("username_show")))
                .getAttribute("value");

        Assert.assertTrue(
                "Login failed",
                welcomeText != null && welcomeText.contains("Hello"));
    }

    @When("the user clicks Forgot Password")
    public void the_user_clicks_forgot_password() {

        getLoginPage().getForgotPasswordLink().click();
    }

    @When("the user create new login")
    public void the_user_create_new_login() {

        getLoginPage().getNewUserRegisterLink().click();
    }

    @Then("the user closes the browser")
    public void the_user_closes_the_browser() {

        quitBrowser();
        login = null;
    }
}