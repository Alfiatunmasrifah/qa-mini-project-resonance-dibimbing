package apitests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginAPITest {

    @Test
    public void loginAPI(){

        String requestBody = "{\n" +
                "  \"email\": \"eve.holt@reqres.in\",\n" +
                "  \"password\": \"cityslicka\"\n" +
                "}";

        Response response = RestAssured
                .given()
                .header("Content-Type","application/json")
                .header("x-api-key","reqres_d1c29f8f0b03497f832cb711267c8521")
                .body(requestBody)
                .post("https://reqres.in/api/login");

        int statusCode = response.getStatusCode();

        System.out.println(response.getBody().asString());

        Assert.assertEquals(statusCode,200);
    }
}