/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uet.construction.lab09_softwaremaintenance;



public class PdfReportFormatter implements ReportFormatter {

    @Override
    public void format(String output) {
        System.out.println("Writing PDF: " + output);
    }
}
