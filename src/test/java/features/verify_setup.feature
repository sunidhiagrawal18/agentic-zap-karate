Feature: Verify Juice Shop and ZAP Setup

  Scenario: Verify Juice Shop is accessible
    Given url 'http://localhost:3000'
    When method get
    Then status 200

  Scenario: Verify API endpoints work
    Given url 'http://localhost:3000/api/products'
    When method get
    Then status 200

  Scenario: Verify through ZAP proxy
    Given url 'http://localhost:3000/api/Categories'
    And configure proxy = { uri: 'http://localhost:8080' }
    When method get
    Then status 200
