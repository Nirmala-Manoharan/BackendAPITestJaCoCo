Feature: Product Management
  Scenario Outline: Create products successfully
    Given The API endpoint is available
    When I send the POST request to create a product with details "<name>", <listPrice>, <salePrice>, <discount>, "<description>", <stock> and "<createdBy>"
    Then Verify the response status code and product details

    Examples:
      | name           | listPrice | salePrice | discount | description    | stock | createdBy |
      | moto g5        | 15000     | 11000     | 4000     | Redmi note pro | 5     | suganya   |

