package com.makersacademy.acebook.feature;

import com.github.javafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PostInOrderTest {
    WebDriver driver;
    Faker faker;

    @BeforeEach
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "/opt/homebrew/bin/chromedriver");
        driver = new ChromeDriver();
        faker = new Faker();
        driver.get("http://localhost:8080/test/reset");
    }

    @AfterEach
    public void tearDown() {
        driver.close();
    }

    @Test
    public void postsAreDisplayedInReverseOrder() {
        String email = faker.name().username() + "@email.com";

        // Sign up
        driver.get("http://localhost:8080/posts");
        driver.findElement(By.linkText("Sign up")).click();
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys("P@55qw0rd");
        driver.findElement(By.name("action")).click();

// Create first post
        driver.findElement(By.name("content")).sendKeys("First post");
        driver.findElement(By.cssSelector("input[value='Post']")).click();

// Wait for page to reload after first post
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.presenceOfElementLocated(By.name("content")));

// Create second post - re-query the content field
        driver.findElement(By.name("content")).sendKeys("Second post");
        driver.findElement(By.cssSelector("input[value='Post']")).click();

// Wait for page to reload after second post
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".card-body p")));

// Re-query after page reload
        List<WebElement> posts = driver.findElements(By.cssSelector(".card-body p"));

        assertTrue(posts.get(0).getText().contains("Second post"));
        assertTrue(posts.get(1).getText().contains("First post"));
    }
}

