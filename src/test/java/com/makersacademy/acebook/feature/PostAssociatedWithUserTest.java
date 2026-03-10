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
        driver.get("http://localhost:8080/");
        driver.findElement(By.linkText("Sign up")).click();
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys("P@55qw0rd");
        driver.findElement(By.name("action")).click();
        System.out.println("URL after signup: " + driver.getCurrentUrl());
        System.out.println("Page source: " + driver.getPageSource());
        // Create a post
        driver.findElement(By.name("content")).sendKeys("My test post");
        driver.findElement(By.cssSelector("input[value='Submit']")).click();

        // Verify the post is associated with the logged in user
        String postText = driver.findElement(By.cssSelector("ul li")).getText();
        assertTrue(postText.contains("My test post"));
        assertTrue(postText.contains(email));
    }
}


