Feature: Departure Late first

  Scenario: Check the departure train list
    Given the user is on the irctc home page for booking Ticket
    When the user enter "<From>" as the Departure station
    When the user enter "<To>" as the Arrival station
    When the user select "<Date>" as the date
    When the user click the search button 
    When the user click on Sort By Duration
    Then Display All the Elements in the Sort By Duration
    When user clicks on Departure Late First
    Then the train list is dispalyed
    Examples: 
      | From         | To           | Date       |
      | Cuddapah     | Secunderabad | 2024-10-31 |
