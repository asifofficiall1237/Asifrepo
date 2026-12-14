package com.stepDefinition;

import com.baseclass.BaseClass;
import com.pageObjectModel.SearchPage;
import io.cucumber.java.en.When;

public class search_Steps extends BaseClass {

    private SearchPage searchPage;

    private SearchPage getSearchPage() {

        if (getDriver() == null) {
            throw new IllegalStateException(
                    "Browser has not been launched");
        }

        if (searchPage == null) {
            searchPage = new SearchPage(getDriver());
        }

        return searchPage;
    }

    @When("the user selects Sydney from the location dropdown")
    public void the_user_selects_sydney_from_the_location_dropdown() {
        getSearchPage().selectLocationByIndex(1);
    }

    @When("the user select Hotel Creek from the hotel dropdown")
    public void the_user_select_Hotel_Creek_from_the_hotel_dropdown() {
        getSearchPage().selectHotelByIndex(1);
    }

    @When("the user select Standard from Room Type dropdown")
    public void the_user_select_Standard_from_Room_Type_dropdown() {
        getSearchPage().selectRoomTypeByIndex(1);
    }

    @When("the user select 1 room from No of Rooms type dropdown")
    public void the_user_select_1_room_from_No_of_Rooms_type_dropDown() {
        getSearchPage().selectNoOfRoomsByIndex(1);
    }

    @When("the user enters check in date")
    public void the_user_enters_check_in_date() {
        getSearchPage().getCheckInDateInput().clear();
        getSearchPage().getCheckInDateInput().sendKeys("01/01/2027");
    }

    @When("the user enters check out date")
    public void the_user_enters_check_out_date() {
        getSearchPage().getCheckOutDateInput().clear();
        getSearchPage().getCheckOutDateInput().sendKeys("05/01/2027");
    }

    @When("the user select 1 one from Adult per Room type dropdown")
    public void the_user_select_1_one_from_Adult_per_Room_type_dropDown() {
        getSearchPage().selectNoOfAdultsByIndex(1);
    }

    @When("the user select 1 one from Children per Room type dropdown")
    public void the_user_select_1_one_from_children_per_Room_type_dropDown() {
        getSearchPage().selectNoOfChildrenByIndex(2);
    }

    @When("the user clicks the Search button")
    public void the_user_clicks_the_search_button() {
        getSearchPage().getSearchButton().click();
    }

    @When("the user clicks the Reset button")
    public void the_user_clicks_the_Reset_button() {
        getSearchPage().getResetButton().click();
    }
}