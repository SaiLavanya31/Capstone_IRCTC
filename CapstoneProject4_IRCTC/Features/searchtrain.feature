Feature: Search Trains on IRCTC

  Scenario Outline: Search for trains from Valid "<From>" to "<To>" on "<Date>"
    Given The user is on the irctc home page for Booking Ticket
    When The user enters "<From>" as the departure station
    When The user enters "<To>" as the arrival station
    When The user selects "<Date>" as the date
    When The user click on the search
    Then validate search page

    Examples: 
      | From      | To           | Date       |
      | Narasapur | Secunderabad | 2024-10-16 |

  Scenario Outline: Search for trains from Invalid "<From>" to "<To>" on "<Date>"
    Given The user is on the irctc home page for Booking Ticket
    When The user enters "<From>" as the departure station
    When The user enters "<To>" as the arrival station
    When The user selects "<Date>" as the date
    When The user clicks the search button

    Examples: 
      | From      | To        | Date       |
      | Narasapur | New Delhi | 2024-10-16 |
