@tag
Feature: Run Debug | Profile

  As an Admin user
  I want to log in to ERP
  And verify Supplier and Customer modules

  @LoginTest
  Scenario: Admin Login

    Given I launch the URL "http://webapp.qedgetech.com/" in a browser
    When I enter username as "admin"
    And I enter password as "master"
    And I click the login button
    Then I should see the dashboard page
    When I close the browser

  @Suppliers
  Scenario Outline: Create Multiple Suppliers

    Given I launch the URL "http://webapp.qedgetech.com/" in a browser
    When I enter username as "admin"
    And I enter password as "master"
    And I click the login button
    And I navigate to the Add Supplier page
    And I capture the supplier number
    When I enter supplier name as "<SupplierName>"
    And I enter address as "<Address>"
    And I enter city as "<City>"
    And I enter country as "<Country>"
    And I enter contact person as "<ContactPerson>"
    And I enter phone number as "<Phone>"
    And I enter email as "<Email>"
    And I click the Add button
    Then I verify the supplier is created
    When I close the browser

    Examples:
      | SupplierName | Address     | City    | Country | ContactPerson | Phone      | Email              |
      | ABC Traders  | Hyderabad   | Hyd     | India   | Ramesh        | 9876543210 | abc@test.com       |
      | XYZ Supplies | Bangalore   | Blr     | India   | Suresh        | 9123456780 | xyz@test.com       |

