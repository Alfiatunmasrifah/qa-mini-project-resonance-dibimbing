package apitests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginAPITest {

    @Test
    public void loginAPI(){

        RestAssured.baseURI = "https://reqres.in/api";

        String requestBody = "{\n" +
                "  \"email\": \"alfiatunmasrifah9@gmail.com\",\n" +
                "  \"password\": \"Test123!\"\n" +
                "}";

        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .header("x-api-key", "reqres_1559f0683b0f4732bb83bac140b34ac1")
                .body(requestBody)
                .post("/auth/login");

        int statusCode = response.getStatusCode();

        System.out.println("Response: " + response.getBody().asString());

        Assert.assertEquals(statusCode,201);
    }
}