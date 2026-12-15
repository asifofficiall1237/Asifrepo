package com.stepDefinition;

import com.baseclass.BaseClass;
import com.pageObjectModel.SHotel;
import io.cucumber.java.en.When;

public class SHotel_Steps extends BaseClass {

    private SHotel sHotel;

    public SHotel_Steps() {
        super();
    }

    @When("the user select the Hotel radio button")
    public void the_user_select_the_Hotel_radio_button() {
        getSHotel().clickRadiobutton0();
    }

    @When("the user click the Continue button")
    public void the_user_click_the_Continue_button() {
        getSHotel().clickContinue();
    }

    private SHotel getSHotel() {
        if (getDriver() == null) {
            throw new IllegalStateException("Browser has not been launched");
        }
        if (sHotel == null) {
            sHotel = new SHotel(getDriver());
        }
        return sHotel;
    }
}
