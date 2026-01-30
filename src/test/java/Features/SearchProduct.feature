Feature: Need to validate product match

  Scenario: User needs to check product match

  Given User is on landing page
  When User enters shortname "Tom" in search box and extract the name
  Then User search with shortname "Tom" in deals page and extract the name
  And Validate both the extracted names of the product
