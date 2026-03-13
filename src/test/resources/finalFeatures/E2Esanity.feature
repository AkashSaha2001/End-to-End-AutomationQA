Feature: OrangeHRM Login Functionality
  As a user, I want to login to OrangeHRM

  @smoke @login
  Scenario Outline: Successful login with valid credentials
    Given I am on the OrangeHRM login page
    When I enter username "<Admin>"
    And I enter password "<password>"
    And I click the login button
    Then I should be redirected to the dashboard

    Examples:
    Admin | password  |
    admin | admin123  |

  @smoke @login
  Scenario: Failed login with invalid credentials
    Given I am on the OrangeHRM login page
    When I enter username "invalidUser"
    And I enter password "wrongPass"
    And I click the login button
    Then I should see an error message "Invalid credentials"
