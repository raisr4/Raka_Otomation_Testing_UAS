package com.praktikum.testing.otomation.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.praktikum.testing.otomation.pages.BasePage;
import com.praktikum.testing.otomation.pages.CartPage;
import com.praktikum.testing.otomation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;

public class PurchaseValidationTest extends BasePage {

    // Inisialisasi ExtentReports dari folder utils di folder test
    ExtentReports extent = ExtentReportManager.getReportInstance();
    ExtentTest test;

    @Test
    public void testCreditCardInvalidInput() {
        // Membuat entri laporan untuk skenario ini
        test = extent.createTest("Purchase Validation - Credit Card Bug Test");

        setup();
        test.info("Browser dibuka dan navigasi ke halaman Cart");

        CartPage cart = new CartPage(driver);

        driver.get("https://www.demoblaze.com/cart.html");
        cart.clickPlaceOrder();
        test.info("Form Place Order terbuka");

        cart.fillName("Raka Tester");
        cart.fillCreditCard("INI-BUKAN-ANGKA-123"); // Mencoba input huruf
        test.info("Menginput data invalid (huruf) ke field Credit Card");

        cart.clickPurchase();
        test.info("Tombol Purchase diklik");

        try {
            String result = cart.getSuccessMessage();
            // Assertion: Mengharap hasil gagal karena input tidak valid
            Assert.assertNotEquals(result, "Thank you for your purchase!",
                    "BUG: Sistem menerima input alfabet pada kolom Credit Card!");
            test.pass("Sistem berhasil menolak input invalid (Skenario Normal)");
        } catch (AssertionError e) {
            test.fail("BUG DETECTED: Sistem tetap memproses transaksi meskipun nomor kartu berisi huruf.");
            throw e; // Tetap throw agar di TestNG hasilnya Fail (tanda silang kuning)
        } finally {
            tearDown();
        }
    }

    @AfterSuite
    public void tearDownReport() {
        // WAJIB: Supaya folder 'reports' dan file 'index.html' muncul
        extent.flush();
    }
}