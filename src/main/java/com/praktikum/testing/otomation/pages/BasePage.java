package com.praktikum.testing.otomation.pages;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public class BasePage {
    public static WebDriver driver;

    public void setup() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        // 1. Mengarahkan Chrome untuk menggunakan DNS Google via HTTPS
        options.addArguments("--dns-over-https-templates=https://dns.google/dns-query");

        // 2. Bypass proxy dan optimasi buffer
        options.addArguments("--no-proxy-server");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--ignore-certificate-errors");



        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com/");
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}