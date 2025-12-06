Feature: Home
  Background:
    Given User open browser

  @homepage
  Scenario Outline: user click <button> on homepage
    When user open "<url>" url
    And user click "<button>" button on homepage
    Then user should be redirect to "<page>" page

    @homepage-1
    Examples:
      |url                    |button      |page        |
      |http://localhost:3000/ |Properties  |Properties  |
    @homepage-2
    Examples:
      |url                    |button      |page        |
      |http://localhost:3000/ |How it Works|How it Works|
    @homepage-3
    Examples:
      |url                    |button      |page        |
      |http://localhost:3000/ |About       |About       |