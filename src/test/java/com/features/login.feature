Feature: Adactin Hotel Application Login
  As a registered user
  I want to login to the Adactin Hotel application
  So that I can access the hotel booking features


  Scenario: Login and search for a hotel
    When the user enters a valid username
    And the user enters a valid password
    And the user clicks the Login button
    When the user selects Sydney from the location dropdown
    And the user select Hotel Creek from the hotel dropdown
    And the user select Standard from Room Type dropdown
    And the user select 1 room from No of Rooms type dropdown
    And the user enters check in date
    And the user enters check out date
    And the user select 1 one from Adult per Room type dropdown
    And the user select 1 one from Children per Room type dropdown
    And the user clicks the Search button
    When the user select the Hotel radio button
    And the user click the Continue button
    When the user enters a FirstName
    And the user enters a LastName
    And the user enters a Address
    And the user enters a CardNo
    And the user Select the CC type
    When the user Select the ExpiryMonth
    When the user Select the ExpiryYear
    When the user Enter the Cvv
    When the user click on book now

