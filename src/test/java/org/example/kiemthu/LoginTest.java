package org.example.kiemthu;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    void testSuccessfulLogin() {
        driver.get("http://the-internet.herokuapp.com/login");

        // Enter username and password
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");

        // Click login button
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Verify successful login
        WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        assertTrue(successMessage.getText().contains("You logged into a secure area!"), "Login was not successful.");

        // Verify on the secure page
        assertTrue(driver.getCurrentUrl().contains("/secure"), "Not redirected to the secure area.");
    }
    
    @Test
    void testFailedLogin() {
        driver.get("http://the-internet.herokuapp.com/login");

        // Enter incorrect username and password
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys("wronguser");
        driver.findElement(By.id("password")).sendKeys("wrongpassword");

        // Click login button
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Verify error message
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        assertTrue(errorMessage.getText().contains("Your username is invalid!"), "Error message not displayed for failed login.");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
