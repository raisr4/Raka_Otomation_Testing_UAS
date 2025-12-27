package com.praktikum.testing.otomation.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.praktikum.testing.otomation.pages.BasePage;
import com.praktikum.testing.otomation.pages.CartPage;
import com.praktikum.testing.otomation.utils.ExtentReportManager;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class CartTest extends BasePage {
    ExtentReports extent = ExtentReportManager.getReportInstance();

    @Test(priority = 1)
    public void testAddToCart() {
        ExtentTest test = extent.createTest("TC-AUT-03: Add Product to Cart");
        setup();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Langkah tambah barang
        driver.findElement(By.linkText("Sony vaio i5")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart"))).click();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        test.pass("Produk berhasil ditambahkan ke keranjang");
        tearDown();
    }

    @Test(priority = 2)
    public void testDeleteFromCart() {
        ExtentTest test = extent.createTest("TC-AUT-04: Delete Product from Cart");
        setup(); // Membuka browser baru
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // WAJIB: Tambah barang dulu karena session baru (keranjang kosong)
        test.info("Menambahkan item prasyarat sebelum penghapusan");
        driver.findElement(By.linkText("Sony vaio i5")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart"))).click();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        // Navigasi ke Cart
        driver.findElement(By.id("cartur")).click();
        CartPage cart = new CartPage(driver);

        // Ambil jumlah awal
        int initial = cart.getCartItemCount();
        test.info("Jumlah item sebelum dihapus: " + initial);

        // Eksekusi Delete
        cart.deleteFirstItem();
        test.info("Klik tombol Delete");

        // Verifikasi
        int after = cart.getCartItemCount();
        test.info("Jumlah item setelah dihapus: " + after);

        Assert.assertTrue(after < initial, "Gagal: Jumlah item tidak berkurang!");
        test.pass("TC-AUT-04: Produk berhasil dihapus dari keranjang");
        tearDown();
    }
}