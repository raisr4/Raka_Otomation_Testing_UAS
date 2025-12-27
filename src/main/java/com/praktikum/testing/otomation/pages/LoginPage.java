package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By loginMenu = By.id("login2");
    By usernameField = By.id("loginusername");
    By passwordField = By.id("loginpassword");
    By loginButton = By.xpath("//button[text()='Log in']");
    By userDisplay = By.id("nameofuser");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void doLogin(String user, String pass) {
        // Klik menu login dan tunggu modal muncul
        wait.until(ExpectedConditions.elementToBeClickable(loginMenu)).click();

        // Tunggu field input muncul di layar
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));

        driver.findElement(usernameField).sendKeys(user);
        driver.findElement(passwordField).sendKeys(pass);

        // Klik login
        driver.findElement(loginButton).click();
    }

    public String getWelcomeMessage() {
        // Tunggu sampai teks "Welcome [user]" muncul di navbar
        return wait.until(ExpectedConditions.visibilityOfElementLocated(userDisplay)).getText();
    }
}