package tests;

import org.openqa.selenium.By;
import base.baseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import org.testng.Assert;

public class LoginTest extends baseTest {

    @Test
    public void loginSuccess(){

        driver.findElement(By.xpath("//*[@id=\"input-email-login\"] "))
                .sendKeys("alfiatunmasrifah9@gmail.com");

        driver.findElement(By.xpath("//input[@id='input-password-login']"))
                .sendKeys("Test123!");

        driver.findElement(By.xpath("//*[@id=\"btn-login\"]"))
                .click();

        try {
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(
                driver.getPageSource().contains("Active Issue")
        );
    }

}