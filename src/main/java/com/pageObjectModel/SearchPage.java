package com.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchPage {
    public SearchPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
}
@FindBy(id = "username_show")
private WebElement welcomeText;

public WebElement getWelcomeText() {
    return welcomeText;
}}