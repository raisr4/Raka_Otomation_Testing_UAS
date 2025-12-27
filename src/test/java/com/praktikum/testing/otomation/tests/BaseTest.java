package com.praktikum.testing.otomation.tests;

import com.aventstack.extentreports.ExtentReports;
import com.praktikum.testing.otomation.pages.BasePage;
import com.praktikum.testing.otomation.utils.ExtentReportManager;
import org.testng.annotations.AfterSuite;

public class BaseTest extends BasePage {
    // Deklarasi report di sini (karena satu folder/package test, tidak akan error)
    public static ExtentReports extent = ExtentReportManager.getReportInstance();

    @AfterSuite
    public void stopReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}