@usermenu
Feature: User menu, menu search and protected screens
  As a signed-in administrator
  I want the user menu, the menu search and the protected screens to behave predictably
  So that I can find help, manage my password and reach sensitive functions safely

  Background:
    Given I am logged in with the demo account

  Scenario: The user menu offers four actions
    When I open the user menu
    Then the user menu offers:
      | About           |
      | Support         |
      | Change Password |
      | Logout          |

  Scenario: About shows the company and version details
    When I choose "About" from the user menu
    Then the About dialog mentions:
      | Company Name         |
      | Version              |
      | Active Employees     |
      | Employees Terminated |

  Scenario: Support points to the help e-mail address
    When I choose "Support" from the user menu
    Then the page card is titled "Getting Started with OrangeHRM"
    And the support e-mail address is "ossupport@orangehrm.com"

  Scenario: Change Password opens the form for the signed-in user
    When I choose "Change Password" from the user menu
    Then the page card is titled "Update Password"
    And the password form names the user "Admin"

  Scenario: A confirmation that differs from the new password is flagged
    When I choose "Change Password" from the user menu
    And I type a new password and a different confirmation
    Then the password form shows the error "Passwords do not match"

  Scenario: Searching the main menu narrows it to the matching modules
    When I search the main menu for "Rec"
    Then the main menu shows only:
      | Recruitment |
      | Directory   |

  Scenario: Maintenance asks for the administrator password again
    When I open the Maintenance module
    Then the access check is titled "Administrator Access"
    And the access check asks for a password
