Feature: Filter and select

  Background:
    Given the browser is launched and the user navigates redbus

  Scenario Outline: User filters and selects cheapest AC bus
    When the user enters "Anakapalle" as source and "Visakhapatnam" as destination and selects "30-Oct-2025" as travel date
    And clicks on Search Buses
    And applies filters as "<Filter>" and "<Value>"
    And sorts the results by "Ratings"
    Then the user selects the first bus in the list

    Examples:
      | Filter                       | Value        |
      | Departure time from source   | 06:00-12:00  |
      | Single window seater/sleeper | Single Seats |
