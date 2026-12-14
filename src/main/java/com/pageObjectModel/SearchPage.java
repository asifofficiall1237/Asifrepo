package com.pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SearchPage {

    public SearchPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "location")
    private WebElement locationDropdown;

    @FindBy(id = "hotels")
    private WebElement hotelDropdown;

    @FindBy(id = "room_type")
    private WebElement roomTypesDropDown;

    @FindBy(id = "room_nos")
    private WebElement numberOfRoomsDropdown;

    @FindBy(id = "datepick_in")
    private WebElement checkInDateInput;

    @FindBy(id = "datepick_out")
    private WebElement checkOutDateInput;

    @FindBy(id = "adult_room")
    private WebElement adultsPerRoomDropdown;

    @FindBy(id = "child_room")
    private WebElement childrenPerRoomDropdown;

    @FindBy(id = "Submit")
    private WebElement searchButton;

    @FindBy(id = "Reset")
    private WebElement resetButton;

    @FindBy(id = "username_show")
    private WebElement welcomeText;


    public void selectLocationByIndex(int index) {
        new Select(locationDropdown).selectByIndex(index);
    }

    public void selectHotelByIndex(int index) {
        new Select(hotelDropdown).selectByIndex(index);
    }

    public void selectRoomTypeByIndex(int index) {
        new Select(roomTypesDropDown).selectByIndex(index);
    }

    public void selectNoOfRoomsByIndex(int index) {
        new Select(numberOfRoomsDropdown).selectByIndex(index);
    }

    public WebElement getCheckInDateInput() {
        return checkInDateInput;
    }

    public WebElement getCheckOutDateInput() {
        return checkOutDateInput;
    }

    public void selectNoOfAdultsByIndex(int index) {
        new Select(adultsPerRoomDropdown).selectByIndex(index);
    }

    public void selectNoOfChildrenByIndex(int index) {
        new Select(childrenPerRoomDropdown).selectByIndex(index);
    }

    public WebElement getSearchButton() {
        return searchButton;
    }

    public WebElement getResetButton() {
        return resetButton;
    }

    public WebElement getWelcomeText() {
        return welcomeText;
    }
}