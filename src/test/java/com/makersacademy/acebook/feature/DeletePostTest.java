package com.makersacademy.acebook.feature;

import com.github.javafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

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
    public void userCanLoginSeeAPostAndDeleteIt() throws InterruptedException {
        String email = faker.name().username() + "@email.com";
        String password = "P@55qw0rd";

        // Sign up
        driver.get("http://localhost:8080/");
        driver.findElement(By.linkText("Sign up")).click();
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.name("action")).click();
        Thread.sleep(1000);

        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page source: " + driver.getPageSource());

        driver.get("http://localhost:8080/posts");
        Thread.sleep(1000);

        // Create a post
        String firstPost = "First test post " + System.currentTimeMillis();

        driver.findElement(By.name("content")).sendKeys(firstPost);
        driver.findElement(By.cssSelector("input[value='Submit']")).click();

        Thread.sleep(1000);

        // Verify post is visible
        assertTrue(driver.getPageSource().contains(firstPost));

        // Delete the post
        driver.findElement(By.cssSelector("input[value='Delete']")).click();

        Thread.sleep(1000);

        // Verify post was deleted
        assertFalse(driver.getPageSource().contains(firstPost));
    }
}