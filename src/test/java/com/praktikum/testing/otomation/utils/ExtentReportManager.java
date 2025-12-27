package com.praktikum.testing.otomation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.reporter.configuration.ViewName;

public class ExtentReportManager {
    private static ExtentReports extent;

    public static ExtentReports getReportInstance() { // Sesuaikan nama method agar sinkron dengan class Test
        if (extent == null) {
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter("reports/TestReport.html");

            // Konfigurasi tambahan untuk stabilitas grafik
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle("UAS PPL - Demoblaze Automation Report");
            sparkReporter.config().setReportName("Hasil Pengujian Otomatis Demoblaze");
            sparkReporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");

            // PAKSA OFFLINE agar library chart dimuat secara lokal
            sparkReporter.config().setOfflineMode(true);

            // Logika Arya: Mengatur agar Dashboard muncul pertama kali
            sparkReporter.viewConfigurer()
                    .viewOrder()
                    .as(new ViewName[] {
                            ViewName.DASHBOARD,
                            ViewName.TEST,
                            ViewName.CATEGORY,
                            ViewName.AUTHOR
                    })
                    .apply();

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            // Tambahkan info sistem untuk melengkapi dashboard
            extent.setSystemInfo("Tester", "Raka Insanul Sukma (QA Engineer)");
            extent.setSystemInfo("Aplikasi", "Demoblaze Ecommerce");
            extent.setSystemInfo("OS", "Windows 10Pro");
        }
        return extent;
    }
}