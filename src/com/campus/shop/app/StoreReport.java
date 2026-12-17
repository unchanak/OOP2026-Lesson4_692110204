package com.campus.shop.app;

import com.campus.shop.model.Date;

// Lab 3 - Task 4: move this file to src/com/campus/shop/app/
public class StoreReport {
    String storeName;
    Date saleDay;                        // OUR com.campus.shop.model.Date
    static int reportsPrinted = 0;

    StoreReport(String storeName, Date saleDay) {
        this.storeName = storeName;
        this.saleDay = saleDay;
    }

    void printHeader() {
        System.out.println("=== " + storeName + " (" + saleDay + ") ===");
        reportsPrinted++;
    }

    void printFooter() {
        System.out.println("Reports printed: " + reportsPrinted);
    }

    long printedAtMillis() {

        return new java.util.Date().getTime();   // Java's com.campus.shop.model.Date, full name
    }

    static int getReportsPrinted() {
        return reportsPrinted;
    }
}
