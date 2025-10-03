// src/test/java/features/enterprise_security_tests.feature
@enterprise
Feature: Enterprise Security Testing with Authentication

Background:
  * url 'http://localhost:3000'
  * configure proxy = { uri: 'http://localhost:8080' }
  * header Content-Type = 'application/json'
  * header X-Security-Scan = 'Enterprise-BDD-Framework'

Scenario: User authentication flow
  Given path '/rest/user/login'
  And request { email: 'admin@juice-sh.op', password: 'admin123' }
  When method post
  Then status 200
  And def authToken = response.headers['Authorization']
  And print 'Authentication successful - ZAP will now scan authenticated areas'

Scenario: Access user profile (authenticated)
  Given path '/rest/user/whoami'
  And header Authorization = authToken
  When method get
  Then status 200
  And match response contains { email: 'admin@juice-sh.op' }

Scenario: Browse products (public area)
  Given path '/api/products'
  When method get
  Then status 200
  And match response.status == 'success'
  And def productCount = response.data.length
  And assert productCount > 0

Scenario: User basket operations (authenticated)
  Given path '/api/BasketItems'
  And header Authorization = authToken
  When method get
  Then status 200

Scenario: Search functionality
  Given path '/rest/products/search'
  And param q = 'apple'
  When method get
  Then status 200

Scenario: User registration test
  Given path '/api/Users'
  And def randomEmail = 'test' + (new Date().getTime()) + '@test.com'
  And request {
    email: randomEmail,
    password: 'Password123!',
    passwordRepeat: 'Password123!',
    securityQuestion: { id: 1, question: 'Test question' },
    securityAnswer: 'Test answer'
  }
  When method post
  Then status 200
