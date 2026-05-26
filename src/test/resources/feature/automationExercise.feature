Feature: Login Functionality

  Background:
    Given user Launch browser and Navigate to url "http://automationexercise.com"
    Then user verify that home page is visible successfully
@sanity
  Scenario: Register User with existing email
    When user click on Signup / Login button
    Then user Verify "New User Signup!" is visible
    When user enter name and already registered email address
    And user click Signup button
    Then user verify error "Email Address already exist!" is visible
@Smoke
  Scenario Outline: Register user
    When user click on Signup / Login button
    Then user Verify "New User Signup!" is visible
    When user enter name as "<name>" and email address as "<email>"
    And user click Signup button
    Then user verify "Enter Account Information" is visible

    Examples:
      | name  | email                 |
      | Madhu | madhu101234@gmail.com |
      | mmmmm | 1234.com              |
      |       | @@@@@@@@              |
      | mxyz  |                       |
