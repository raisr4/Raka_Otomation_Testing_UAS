package com.praktikum.testing.otomation.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.praktikum.testing.otomation.pages.BasePage;
import com.praktikum.testing.otomation.pages.ContactPage;
import com.praktikum.testing.otomation.utils.ExtentReportManager;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class ContactTest extends BasePage {
    ExtentReports extent = ExtentReportManager.getReportInstance();

    @Test
    public void testSendContactMessage() {
        ExtentTest test = extent.createTest("TC-AUT-06: Contact - Send Message");
        setup();
        driver.findElement(By.linkText("Contact")).click();

        ContactPage contact = new ContactPage(driver);
        contact.fillContactForm("raka@test.com", "Raka Tester", "Pesan UAS PPL");
        contact.clickSendMessage();

        test.pass("Pesan berhasil dikirim melalui formulir kontak.");
        tearDown();
    }
}