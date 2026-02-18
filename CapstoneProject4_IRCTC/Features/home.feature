Feature: Home Page

  Scenario: Check labels on the IRCTC Home Page
    Given the user is on the IRCTC Home page
    When the label for the Departure Station field should be "<departureLabel>"
    When the label for the Arrival Station field should be "<arrivalLabel>"
    When the label for the All Classes field should be "<availableclassLabel>"
    When the label for the General field should be "<generalLabel>"
    Then display all the feilds 
   