@person
Feature: Save person - success

  Scenario: Save a person without phones
    Given the following person payload:
      """json
      {
        "name": "Ana Souza",
        "email": "ana.souza@example.com"
      }
      """
    When I save the person
    Then the response status should be 201
    And the response body should match:
      """json
      {
        "name": "Ana Souza",
        "email": "ana.souza@example.com"
      }
      """
    And the saved person should be found at the returned location
    And the location header should be present

  Scenario: Save a person with an empty phone list
    Given the following person payload:
      """json
      {
        "name": "Bruno Lima",
        "email": "bruno.lima@example.com",
        "phones": []
      }
      """
    When I save the person
    Then the response status should be 201
    And the response body should match:
      """json
      {
        "name": "Bruno Lima",
        "email": "bruno.lima@example.com",
        "phones": []
      }
      """
    And the saved person should be found at the returned location

  Scenario: Save a person with one primary phone
    Given the following person payload:
      """json
      {
        "name": "Carla Dias",
        "email": "carla.dias@example.com",
        "phones": [
          { "number": "11987654321", "primary": true }
        ]
      }
      """
    When I save the person
    Then the response status should be 201
    And the response body should match:
      """json
      {
        "name": "Carla Dias",
        "email": "carla.dias@example.com",
        "phones": [
          { "number": "11987654321", "primary": true }
        ]
      }
      """
    And the saved person should be found at the returned location

  Scenario: Save a person with several phones
    Given the following person payload:
      """json
      {
        "name": "Diego Rocha",
        "email": "diego.rocha@example.com",
        "phones": [
          { "number": "11987654321", "primary": true },
          { "number": "21912345678", "primary": false }
        ]
      }
      """
    When I save the person
    Then the response status should be 201
    And the response body should match:
      """json
      {
        "name": "Diego Rocha",
        "email": "diego.rocha@example.com",
        "phones": [
          { "number": "11987654321", "primary": true },
          { "number": "21912345678", "primary": false }
        ]
      }
      """
    And the saved person should be found at the returned location

  Scenario: save myself without phone
    Given the following person payload:
      """json
      {
        "name": "Davi Jr",
        "email": "davi.junior@example.com"
      }
      """
    When I save the person
    Then the response status should be 201
