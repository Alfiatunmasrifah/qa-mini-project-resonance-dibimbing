package apitests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateTicketAPITest {

    @Test
    public void createTicket(){

        RestAssured.baseURI = "https://reqres.in/api";

        String requestBody = "{\n" +
                "  \"name\": \"Test Ticket\",\n" +
                "  \"job\": \"QA Automation\"\n" +
                "}";

        Response response = RestAssured
                .given()
                .header("Content-Type","application/json")
                .header("x-api-key", "reqres_1559f0683b0f4732bb83bac140b34ac1")
                .body(requestBody)
                .post("/users");

        System.out.println("Response: " + response.getBody().asString());

        Assert.assertEquals(response.getStatusCode(), 201);
    }
}