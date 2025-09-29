Feature: This feature will ...

  #    Background
  Background:
    Given i have opened a browser

    # Scenario
  Scenario:
    When i navigate to the homepage
    And input the following form data:
      | firstName | lastName   | email              | gender | dOB        | mobile      | hobbies | subject | picture      | address       | city    | state      | zip    | comment   |
      | Rio       | Darlington | rioemail@gmail.com | male   | 20/02/2007 | 01238233671 | Sports  | Java    | CatImage.JPG | 12 over there | bigcity | california | 101716 | completed |
    Then I confirm the final page:

