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

public class DeletePostTest {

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
    public void userCanLoginSeeAPostAndDeleteIt() {
        String email = faker.name().username() + "@email.com";
        String password = "P@55qw0rd";

        // Sign up
        driver.get("http://localhost:8080/");
        driver.findElement(By.linkText("Sign up")).click();
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.name("action")).click();

        // Create a post
        driver.findElement(By.name("content")).sendKeys("My test post");
        driver.findElement(By.cssSelector("input[value='Submit']")).click();

        // Verify post is visible
        String postContent = driver.findElement(By.xpath("//*[contains(text(), 'My test post')]")).getText();
        assertTrue(postContent.contains("My test post"));

        // Delete all posts
        driver.findElement(By.cssSelector("input[value='Delete All Posts']")).click();

        // Re-query the page after reload
        List<WebElement> posts = driver.findElements(By.xpath("//*[contains(text(), 'My test post')]"));
        assertTrue(posts.isEmpty());
    }

}


