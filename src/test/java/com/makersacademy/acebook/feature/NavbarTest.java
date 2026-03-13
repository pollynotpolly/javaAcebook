package com.makersacademy.acebook.feature;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.github.javafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavbarTest {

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
    public void profileLinkNavigatesToProfile() throws InterruptedException {
        String email = faker.name().username() + "@email.com";

        driver.get("http://localhost:8080/");
        driver.findElement(By.linkText("Login")).click();
        Thread.sleep(2000);

        driver.findElement(By.linkText("Sign up")).click();
        Thread.sleep(2000);

        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys("P@55qw0rd");
        driver.findElement(By.name("action")).click();
        Thread.sleep(3000);

        driver.findElement(By.linkText("Profile")).click();
        assertEquals("http://localhost:8080/profile", driver.getCurrentUrl());
    }

    @Test
    public void postsLinkNavigatesToPosts() throws InterruptedException {
        String email = faker.name().username() + "@email.com";

        driver.get("http://localhost:8080/");
        driver.findElement(By.linkText("Login")).click();
        Thread.sleep(2000);

        driver.findElement(By.linkText("Sign up")).click();
        Thread.sleep(2000);

        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys("P@55qw0rd");
        driver.findElement(By.name("action")).click();
        Thread.sleep(3000);

        driver.findElement(By.linkText("Posts")).click();
        assertEquals("http://localhost:8080/posts", driver.getCurrentUrl());
    }
}