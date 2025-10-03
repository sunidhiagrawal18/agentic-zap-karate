Feature: OWASP Juice Shop API Tests

Background:
  * url 'http://localhost:3000'
  * header Accept = 'application/json'

Scenario: Get main page
  Given path '/'
  When method get
  Then status 200

Scenario: Get products
  Given path '/api/products'
  When method get
  Then status 200

Scenario: Get categories
  Given path '/api/Categories'
  When method get
  Then status 200
