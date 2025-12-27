package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    // Locators untuk fungsionalitas Cart dan Purchase
    By btnPlaceOrder = By.xpath("//button[text()='Place Order']");
    By fieldName = By.id("name");
    By fieldCard = By.id("card");
    By btnPurchase = By.xpath("//button[text()='Purchase']");
    By msgSuccess = By.xpath("//h2[contains(text(),'Thank you')]");
    By btnDelete = By.xpath("(//a[text()='Delete'])[1]");
    By cartRows = By.xpath("//tr[@class='success']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Methods yang dibutuhkan oleh PurchaseValidationTest
    public void clickPlaceOrder() { driver.findElement(btnPlaceOrder).click(); }
    public void fillName(String name) { driver.findElement(fieldName).sendKeys(name); }
    public void fillCreditCard(String card) { driver.findElement(fieldCard).sendKeys(card); }
    public void clickPurchase() { driver.findElement(btnPurchase).click(); }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(msgSuccess)).getText();
    }

    // Methods yang dibutuhkan oleh CartTest
    public void deleteFirstItem() {
        wait.until(ExpectedConditions.elementToBeClickable(btnDelete)).click();
    }

    public int getCartItemCount() {
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        return driver.findElements(cartRows).size();
    }
}