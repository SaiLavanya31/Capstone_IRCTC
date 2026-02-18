Feature: Modification

  Scenario Outline: Modifaction in the results
    Given the user is on the IRCTC home page for booking ticket
    When the user enter "<From>" as the Departure Station
    When the user enter "<To>" as the Arrival Station
    When the user select "<Date>" as the Date
    When the user click the Search button
    When user click on All Classes
    When user click on the Modify Search
    Then display the modification results

    Examples: 
      | From     | To           | Date       |
      | Cuddapah | Secunderabad | 2024-10-31 |
