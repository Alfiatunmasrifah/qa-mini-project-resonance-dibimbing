package tests;

import base.baseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CreateTicketTest extends baseTest {

    @Test
    public void createTicketSuccess(){

        // LOGIN
        driver.findElement(By.xpath("//*[@id=\"input-email-login\"]"))
                .sendKeys("angelica10072003@gmail.com");

        driver.findElement(By.xpath("//input[@id='input-password-login']"))
                .sendKeys("angel10");

        driver.findElement(By.xpath("//*[@id=\"btn-login\"]"))
                .click();


        try { Thread.sleep(3000); } catch (Exception e){}

        // CLICK CREATE TICKET
        driver.findElement(By.xpath("//button[contains(text(),'Create Ticket')]"))
                .click();

        try { Thread.sleep(2000); } catch (Exception e){}

        // INPUT TITLE
        driver.findElement(By.xpath("//input[@placeholder='Title']"))
                .sendKeys("");

        // INPUT DESCRIPTION
        driver.findElement(By.xpath("//textarea"))
                .sendKeys("Ini test dari automation");

        // SUBMIT
        driver.findElement(By.xpath("//button[contains(text(),'Submit')]"))
                .click();

        try { Thread.sleep(3000); } catch (Exception e){}

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // VALIDASI (misalnya balik ke halaman list)
        Assert.assertTrue(
                driver.findElement(By.xpath("//*[contains(text(),'Active Issue')]"))
                        .isDisplayed()
        );
    }
}