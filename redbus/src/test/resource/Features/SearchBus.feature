Feature: Search APSRTC buses

  Background:
    Given the browser is launched and the user navigates to the redbus website

  Scenario Outline: Search buses between two cities
    When the user scrolls down to government buses and clicks on APSRTC
    And enters source, destination and date from <rowno> and <sheetno>
    And clicks on "Search Buses"
    Then the list of available buses should be displayed
    And a screenshot is captured

    Examples:
      | rowno | sheetno |
      | 0     | 0       |
      | 1     | 0       |
      | 2     | 0       |
      | 3     | 0       |
      | 4     | 0       |

