package com.pageObjectModel; // update to match your actual page package

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectHotel {

    @FindBy(id = "radiobutton_0")
    private WebElement radiobutton_0;

    @FindBy(id = "continue")
    private WebElement continueButton;

    public SelectHotel(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void clickRadiobutton0() {
        radiobutton_0.click();
    }

    public void clickContinue() {
        continueButton.click();
    }
}
