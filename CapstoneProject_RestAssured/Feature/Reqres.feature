Feature: Reqres in API testing

  Scenario: Get all users
    Given I have a base URI of "https://reqres.in"
    When I send a GET request to "/api/users?page=2"
    Then the response status code should be 200

  Scenario: Get One user
    Given I have a base URI of "https://reqres.in"
    When I send a GET request to "/api/users/2"
    Then the response status code should be 200

  Scenario Outline: Create Post
    Given I have a base URI of "https://reqres.in"
    When I send a POST request to "/api/users" with body as "<RequestBody>"
    Then the response time less than 5000

    Examples: 
      | RequestBody                                            |
      | { \\"name\\": \\"morpheus\\", \\"job\\": \\"leader\\"} |

  Scenario Outline: Update post
    Given I have a base URI of "https://reqres.in"
    When I send a PUT request to "/api/users/2" with body as "<RequestBody>"
    Then the response time less than 5000

    Examples: 
      | RequestBody                                                   |
      | { \\"name\\": \\"morpheus\\", \\"job\\": \\"zion resident\\"} |

  Scenario Outline: Partially Update a post
    Given I have a base URI of "https://reqres.in"
    When I send a PATCH request to "/api/users/2" with body as "<RequestBody>"
    Then the response time less than 5000

    Examples: 
      | RequestBody                                                   |
      | { \\"name\\": \\"morpheus\\", \\"job\\": \\"zion resident\\"} |

  Scenario: Delete a post
    Given I have a base URI of "https://reqres.in"
    When I send a DELETE request to "/api/users/2"
    Then the response status code should be 200
