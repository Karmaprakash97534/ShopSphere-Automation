Feature: Demo user login
  As a demo store user
  I want to sign in
  So that I can view the products

  @smoke @ui
  Scenario: Valid demo user logs in
    Given the user opens the ShopSphere demo login page
    When the user signs in with the demo account
    Then the products page should be displayed
