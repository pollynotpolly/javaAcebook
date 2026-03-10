package com.makersacademy.acebook.feature;

import com.github.javafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UpdatePostTest {

    WebDriver driver;
    Faker faker;

    @BeforeEach
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "/opt/homebrew/bin/chromedriver");
        driver = new ChromeDriver();
        faker = new Faker();
    }

    @AfterEach
    public void tearDown() {
        driver.close();
    }

    @Test
    public void userCanLoginSeeAPostAndUpdateIt() {
        String email = faker.name().username() + "@email.com";
        String password = "P@55qw0rd";

        // Sign up
        driver.get("http://localhost:8080/");
        driver.findElement(By.linkText("Sign up")).click();
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.name("action")).click();

        // Create a post
        driver.findElement(By.name("title")).sendKeys("Test Title");
        driver.findElement(By.name("content")).sendKeys("My test post");
        driver.findElement(By.cssSelector("input[value='Submit']")).click();

        // Verify post is visible
        String postTitle = driver.findElement(By.xpath("//*[contains(text(), 'Test Title')]")).getText();
        String postContent = driver.findElement(By.xpath("//*[contains(text(), 'My test post')]")).getText();
        assertTrue(postContent.contains("My test post"));

        driver.findElement(By.linkText("Update Post")).click();

        // wait
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.presenceOfElementLocated(By.name("title")));

        // edit page - fill form
        WebElement titleField = driver.findElement(By.name("title"));
        WebElement contentField = driver.findElement(By.name("content"));
        titleField.clear();
        titleField.sendKeys("Test Title");
        contentField.clear();
        contentField.sendKeys("My test post is better than before");
        driver.findElement(By.cssSelector("input[value='Update Post']")).click();

        // Re-query the page after reload
        String updatedTitle = driver
                .findElement(By.xpath("//*[contains(text(), 'Test Title')]"))  // ← Changed
                .getText();
        String updatedContent = driver
                .findElement(By.xpath("//*[contains(text(), 'My test post is better than before')]"))  // ← Changed
                .getText();

        assertTrue(updatedTitle.contains("Test Title"));
        assertTrue(updatedContent.contains("My test post is better than before"));
    }

}
