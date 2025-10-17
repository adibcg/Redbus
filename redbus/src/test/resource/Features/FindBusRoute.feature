
Feature: Validate specific bus route in suggestions

  Background:
    Given the browser is launched to redbus 
    
  Scenario: Bus route is found in the list
    When the user scrolls down to government buses and clicks on APSRTC
    And extracts all available routes and timings and from there searches for the route "<routeName>" from TestNG parameters
    Then the route should be found and logged
    And the user clicks on Book Now 

#  Scenario: Bus route is not found in the list
#    When the user scrolls down to government buses and clicks on APSRTC
#    And extracts all available routes and timings and from there searches for the route "<invalidRouteName>" from TestNG parameters
#    Then a RouteNotFoundException should be thrown and logged
