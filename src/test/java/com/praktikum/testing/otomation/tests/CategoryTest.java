package com.praktikum.testing.otomation.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.praktikum.testing.otomation.pages.BasePage;
import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CategoryTest extends BasePage {
    // Memanggil instance report dari folder utils di folder test
    ExtentReports extent = ExtentReportManager.getReportInstance();

    @Test
    public void testLaptopCategoryDisplay() {
        ExtentTest test = extent.createTest("Inventory Test - Laptop Category");
        setup();
        test.info("Browser dibuka dan navigasi ke Demoblaze");

        HomePage home = new HomePage(driver);
        home.clickLaptopCategory();
        test.info("Mengeklik kategori Laptops");

        int count = home.getProductCount();
        test.info("Jumlah produk yang ditemukan: " + count);

        try {
            Assert.assertTrue(count > 0, "Gagal: Kategori Laptops tidak menampilkan produk.");
            test.pass("Kategori Laptops berhasil menampilkan produk.");
        } catch (AssertionError e) {
            test.fail("Kategori Laptops kosong.");
            throw e;
        } finally {
            tearDown();
        }
    }
}