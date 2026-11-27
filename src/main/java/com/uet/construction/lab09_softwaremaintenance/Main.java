/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uet.construction.lab09_softwaremaintenance;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> reportData = Arrays.asList(
                "Student A",
                "Student B",
                "Student C"
        );

        // PDF Report
        ReportFormatter pdfFormatter = new PdfReportFormatter();
        Notifier notifier = new ConsoleNotifier();

        ReportManager pdfManager
                = new ReportManager(pdfFormatter, notifier);

        System.out.println("=== PDF REPORT ===");
        pdfManager.generate(reportData, true);

        // CSV Report
        ReportFormatter csvFormatter = new CsvReportFormatter();

        ReportManager csvManager
                = new ReportManager(csvFormatter, notifier);

        System.out.println("\n=== CSV REPORT ===");
        csvManager.generate(reportData, false);
    }
}
