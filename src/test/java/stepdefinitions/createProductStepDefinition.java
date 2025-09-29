package stepdefinitions;

import database.DatabaseHelper;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static junit.framework.Assert.assertEquals;
import static junit.framework.Assert.assertTrue;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

@JsonIgnoreProperties(ignoreUnknown = true)
class Product{

    private String id;
    private String name;
    private long listPrice;
    private long salePrice;
    private long discount;
    private String description;
    private int stock;
    private String createdBy;
    private Date createdDate;
    private String updatedBy;
    private Date updatedDate;

    public Product(String name, long listPrice, long salePrice, long discount, String description, int stock, String userName){
        this.name = name;
        this.listPrice = listPrice;
        this.salePrice = salePrice;
        this.discount = discount;
        this.description = description;
        this.name = name;
        this.stock = stock;
        this.createdBy = userName;
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getListPrice() {
        return listPrice;
    }

    public void setListPrice(long listPrice) {
        this.listPrice = listPrice;
    }

    public long getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(long salePrice) {
        this.salePrice = salePrice;
    }

    public long getDiscount() {
        return discount;
    }

    public void setDiscount(long discount) {
        this.discount = discount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
}
public class createProductStepDefinition {

    private RequestSpecification request;
    private Response response;
    private Product productRequest;
    private DatabaseHelper dbHelper;
    private static final String url = "jdbc:mysql://localhost:3306/demo";
    private static final String username = "root";
    private static final String password = "Password@3012";
    private static final String BASE_URL = "http://localhost:8081/product";

    @Given("The API endpoint is available")
    public void the_api_endpoint_is_available() {
        request = RestAssured.given().baseUri(BASE_URL);
    }

    @When("I send the POST request to create a product with details {string}, {int}, {int}, {int}, {string}, {int} and {string}")
    public void i_send_the_post_request_to_create_a_product_with_details(String name, int listPrice, int salePrice, int discount, String description, int stock, String username) {
        productRequest = new Product(name, listPrice, salePrice, discount, description, stock, username);
        request = request.contentType(ContentType.JSON).body(productRequest);
        response = request.post("/create");
    }

    @Then("Verify the response status code and product details")
    public void verify_the_response_status_code_and_product_details() {
        assertEquals(response.getStatusCode(), 200);
        try {
            dbHelper = new DatabaseHelper(url, username, password);
            String query = "select * from product where name =" + "\"" + productRequest.getName() +"\";";
            ResultSet result = dbHelper.executeQuery(query);
            if(result.next()){
                assertTrue("Id should be generated", result.getString("id") != null );
                assertEquals(result.getString("name"), productRequest.getName());
                assertEquals(result.getLong("list_price"), productRequest.getListPrice());
                assertEquals(result.getLong("sale_price"), productRequest.getSalePrice());
                assertEquals(result.getLong("discount"), productRequest.getDiscount());
                assertEquals(result.getString("description"), productRequest.getDescription());
                assertEquals(result.getInt("stock"), productRequest.getStock());
                assertEquals(result.getString("created_by"), productRequest.getCreatedBy());
            }
            else {
                assertTrue("Create product is failed", result == null);
            }
            dbHelper.closeConnection();
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
