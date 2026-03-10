package com.makersacademy.acebook.feature;

import com.github.javafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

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
    }

    @AfterEach
    public void tearDown() {
        driver.close();
    }

    @Test
    public void postsAreDisplayedInReverseOrder() {
        String email = faker.name().username() + "@email.com";

        // Sign up
        driver.get("http://localhost:8080/");
        driver.findElement(By.linkText("Sign up")).click();
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys("P@55qw0rd");
        driver.findElement(By.name("action")).click();

        // Create first post
        driver.findElement(By.name("content")).sendKeys("First post");
        driver.findElement(By.cssSelector("input[value='Submit']")).click();

        // Create second post
        driver.findElement(By.name("content")).sendKeys("Second post");
        driver.findElement(By.cssSelector("input[value='Submit']")).click();

        // Get all posts in order
        List<WebElement> posts = driver.findElements(By.cssSelector("ul li"));

        assertEquals("Second post", posts.get(0).getText());
        assertEquals("First post", posts.get(1).getText());
    }
}
