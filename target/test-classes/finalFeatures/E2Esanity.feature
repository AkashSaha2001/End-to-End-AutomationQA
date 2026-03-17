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
    |Admin | password  |
    |Admin | admin123  |

  @smoke @login
  Scenario Outline: Failed login with invalid credentials
    Given I am on the OrangeHRM login page
    When I enter username "<invalidUser>"
    And I enter password "<wrongPass>"
    And I click the login button
    Then I should see an error message "<errorMessage>"

    Examples:
      | invalidUser | wrongPass | errorMessage        |
      | admin       | password  | Invalid credentials |



    Scenario Outline: After Login User goes to the Admin panel & search a user and edit the details of the user
      Given I am on the OrangeHRM login page
      When I enter username "<Admin>"
      And I enter password "<password>"
      And I click the login button
      Then I should be redirected to the dashboard
      And user goes to the Admin section
#      And user should validate the page name is "<PageName>"

      Examples:
        | Admin | password | PageName  |
        | admin | admin123 | Dashboard |



