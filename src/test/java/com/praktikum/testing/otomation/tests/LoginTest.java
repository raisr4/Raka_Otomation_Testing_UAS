package com.praktikum.testing.otomation.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.praktikum.testing.otomation.pages.BasePage;
import com.praktikum.testing.otomation.pages.LoginPage;
import com.praktikum.testing.otomation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BasePage {
    ExtentReports extent = ExtentReportManager.getReportInstance();

    @Test
    public void testValidLogin() {
        ExtentTest test = extent.createTest("TC-AUT-01: Authentication - Valid Login");
        setup();
        LoginPage login = new LoginPage(driver);

        test.info("Melakukan login dengan user: uas_qa_user");
        login.doLogin("uas_qa_user", "password123");

        try {
            String welcomeText = login.getWelcomeMessage();
            Assert.assertTrue(welcomeText.contains("Welcome"), "Teks Welcome tidak ditemukan.");
            test.pass("Login berhasil, Welcome message muncul.");
        } catch (Exception e) {
            test.fail("Login gagal: " + e.getMessage());
            throw e;
        } finally {
            tearDown();
        }
    }
}