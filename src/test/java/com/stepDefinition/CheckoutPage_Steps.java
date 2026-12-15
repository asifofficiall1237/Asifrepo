package com.stepDefinition;

import com.baseclass.BaseClass;
import com.pageObjectModel.checkoutpage;
import io.cucumber.java.en.When;

public class CheckoutPage_Steps extends BaseClass {

    // Declare Page Object reference variable
    private checkoutpage checkoutPage;

    // Create and return Page Object
    private checkoutpage getCheckoutPage() {

        // Check whether browser is launched
        if (getDriver() == null) {
            throw new IllegalStateException(
                    "Browser has not been launched"
            );
        }

        // Create Page Object only once
        if (checkoutPage == null) {
            checkoutPage = new checkoutpage(getDriver());
        }

        // Return Page Object
        return checkoutPage;
    }
    @When("the user enters a FirstName")
    public void the_user_enters_a_FirstName() {
        getCheckoutPage().getUsername().sendKeys("Mohamed");
    }

    @When("the user enters a LastName")
    public void the_user_enters_a_LastName() {
        getCheckoutPage().getLast_name().sendKeys("Asif");
    }

    @When("the user enters a Address")
    public void the_user_enters_a_Address() {
        getCheckoutPage().getAddress().sendKeys("Plot B, sarojini Avenue, 3rd street, Moolachatram, madhavaram");
    }

    @When("the user enters a CardNo")
    public void the_user_enters_a_CardNo() {
        getCheckoutPage().getCc_num().sendKeys("1234567890123456");
    }

    @When("the user Select the CC type")
    public void the_user_select_the_cc_type(){
        getCheckoutPage().selectCctypeByIndex(2);

    }

    @When("the user Select the ExpiryMonth")
    public void the_user_select_the_ExpiryMonth(){
        getCheckoutPage().selectExpirymonthByIndex(4);


    }
    @When("the user Select the ExpiryYear")
    public void the_user_select_the_ExpiryYear(){
        getCheckoutPage().selectExpiryyearByIndex(3);
    }

    @When("the user Enter the Cvv")
    public void the_user_Enter_the_cvv(){
        getCheckoutPage().getCc_cvv().sendKeys("987");
    }

    @When("the user click on book now")
    public void the_user_click_on_book_now(){
        getCheckoutPage().getBook_now().click();
    }















}