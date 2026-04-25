Feature: Reqres User API

  Background:
    Given the base URL is "https://reqres.in/api"

  Scenario: Get a single user by ID
    When I send a GET request to "/users/2"
    Then the response status code should be 200
    And the response should contain "email" with value "janet.weaver@reqres.in"
    And the response should contain "first_name" with value "Janet"

  Scenario: Get a list of users on page 1
    When I send a GET request to "/users?page=1"
    Then the response status code should be 200
    And the response "page" field should equal 1
    And the response "data" array should not be empty

  Scenario: Request a non-existent user returns 404
    When I send a GET request to "/users/9999"
    Then the response status code should be 404
