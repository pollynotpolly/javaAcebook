package com.makersacademy.acebook.feature;

import static org.junit.jupiter.api.Assertions.*;

import com.github.javafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CommentTest {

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

    private void signUpAndGoToPosts() {
        String email = faker.name().username() + "@email.com";
        driver.get("http://localhost:8080/");
        driver.findElement(By.linkText("Sign up")).click();
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys("P@55qw0rd");
        driver.findElement(By.name("action")).click();
        driver.findElement(By.linkText("Posts")).click();
    }

    @Test
    public void userCanLeaveACommentOnAPost() {
        signUpAndGoToPosts();

        // Create a post first
        String postContent = faker.lorem().sentence();
        driver.findElement(By.cssSelector("input[name='content']")).sendKeys(postContent);
        driver.findElement(By.cssSelector("input[type='submit'][value='Submit']")).click();

        // Leave a comment on the first post
        String commentContent = faker.lorem().sentence();
        driver.findElement(By.cssSelector("input[placeholder='Leave a gem....']")).sendKeys(commentContent);
        driver.findElement(By.cssSelector("form[action*='/comments'] button[type='submit']")).click();

        // Assert comment appears on the page
        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains(commentContent));
    }

    @Test
    public void commentAppearsUnderCorrectPost() {
        signUpAndGoToPosts();

        // Create a post
        String postContent = faker.lorem().sentence();
        driver.findElement(By.cssSelector("input[name='content']")).sendKeys(postContent);
        driver.findElement(By.cssSelector("input[type='submit'][value='Submit']")).click();

        // Leave a comment
        String commentContent = "Unique comment: " + faker.lorem().word();
        driver.findElement(By.cssSelector("input[placeholder='Leave a gem....']")).sendKeys(commentContent);
        driver.findElement(By.cssSelector("form[action*='/comments'] button[type='submit']")).click();


        String firstCommentText = driver.findElement(
                By.cssSelector("li ul li")
        ).getText();
        assertEquals(commentContent, firstCommentText);
    }
}