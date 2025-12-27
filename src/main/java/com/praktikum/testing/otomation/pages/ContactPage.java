package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactPage {
    WebDriver driver;

    public ContactPage(WebDriver driver) { this.driver = driver; }

    public void fillContactForm(String email, String name, String message) {
        driver.findElement(By.id("recipient-email")).sendKeys(email);
        driver.findElement(By.id("recipient-name")).sendKeys(name);
        driver.findElement(By.id("message-text")).sendKeys(message);
    }

    public void clickSendMessage() {
        driver.findElement(By.xpath("//button[text()='Send message']")).click();
    }
}