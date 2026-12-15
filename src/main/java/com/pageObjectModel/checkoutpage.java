package com.pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class checkoutpage {

    public checkoutpage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "first_name")
    private WebElement first_name;

    @FindBy(id = "last_name")
    private WebElement last_name;

    @FindBy(id ="address")
    private WebElement address;

    @FindBy(id="cc_num")
    private WebElement cc_num;

    @FindBy(id ="cc_type")
    private WebElement cctypeDropdown;

    @FindBy(id="cc_exp_month")
    private WebElement expirymonthDropdown;

    @FindBy(id="cc_exp_year")
    private WebElement expiryyearDropdown;

    @FindBy(id="cc_cvv")
    private WebElement Cc_cvv;

    @FindBy(id="book_now")
    private WebElement Book_now;




    public WebElement getUsername() {

        return first_name;
    }

    public WebElement getLast_name(){
        return last_name;
    }
    public WebElement getAddress(){
        return address;
    }
    public WebElement getCc_num(){
        return cc_num;
    }
    public void selectCctypeByIndex(int Index) {
        new Select(cctypeDropdown).selectByIndex(Index);

    }
    public void selectExpirymonthByIndex(int Index){
        new Select(expirymonthDropdown).selectByIndex(Index);
    }

    public void selectExpiryyearByIndex(int Index){
        new Select(expiryyearDropdown).selectByIndex(Index);

    }

    public WebElement getCc_cvv() {
        return Cc_cvv;
    }

    public WebElement getBook_now() {
        return Book_now;
    }
}

