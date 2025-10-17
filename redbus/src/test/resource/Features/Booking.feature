
Feature: Book APSRTC ticket using passenger data 

  Background:
    Given the browser is launched and the user navigates to the APSRTC booking website

  Scenario: Book ticket with passenger details from Excel
    When the user enters source, destination, and travel date
    And clicks on Search Buses and clicks on the first bus
    And selects a seat
    And selects boarding point, and departure point
    And clicks on Fill Passenger Details
    And fills in passenger details
    Then the user clicks on Continue Booking