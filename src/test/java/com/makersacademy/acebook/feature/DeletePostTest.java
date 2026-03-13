package com.makersacademy.acebook.feature;

import com.github.javafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DeletePostTest {

    WebDriver driver;
    Faker faker;

    @BeforeEach
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "/opt/homebrew/bin/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        faker = new Faker();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void userCanSeeAPostAndDeleteIt() throws InterruptedException {

        String email = faker.name().username() + "@email.com";
        String password = "Password1!";

        driver.get("http://localhost:8080/");
        driver.findElement(By.linkText("Login")).click();

        Thread.sleep(2000);

        driver.findElement(By.linkText("Sign up")).click();

        Thread.sleep(2000);

        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[name='action']")).click();

        Thread.sleep(4000);

        driver.get("http://localhost:8080/posts");

        Thread.sleep(1000);

        String firstPost = "First test post " + System.currentTimeMillis();

        driver.findElement(By.name("content")).sendKeys(firstPost);
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("input[value='Post']")).click();

        Thread.sleep(1000);

        assertTrue(driver.getPageSource().contains(firstPost));

        driver.findElement(By.cssSelector("input[value='Delete']")).click();

        Thread.sleep(1000);

        assertFalse(driver.getPageSource().contains(firstPost));
    }
}