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


public class PostAssociatedWithUserTest {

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
    public void loggedInUserCanCreatePostAssociatedWithTheirAccount() {
        String email = faker.name().username() + "@email.com";

        // Sign up
        driver.get("http://localhost:8080/posts");
        driver.findElement(By.linkText("Sign up")).click();
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys("P@55qw0rd");
        driver.findElement(By.name("action")).click();

        // Create a post
        driver.findElement(By.name("content")).sendKeys("My test post");
        driver.findElement(By.cssSelector("input[value='Post']")).click();

        // Wait for post to appear
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".card-body p")));

        // Verify post content
        String postContent = driver.findElement(By.cssSelector(".card-body p")).getText();
        assertTrue(postContent.contains("My test post"));

        // Verify post is associated with the logged in user
        String postedBy = driver.findElement(By.cssSelector(".card-body small")).getText();
        assertTrue(postedBy.contains(email.split("@")[0]));
    }
}


