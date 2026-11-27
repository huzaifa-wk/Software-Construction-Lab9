/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uet.construction.lab09_softwaremaintenance;

import java.util.List;
import java.util.Objects;

public class ReportManager {

    private final ReportFormatter formatter;
    private final Notifier notifier;

    // Constructor Dependency Injection
    public ReportManager(ReportFormatter formatter, Notifier notifier) {
        this.formatter = Objects.requireNonNull(formatter);
        this.notifier = Objects.requireNonNull(notifier);
    }

    public void generate(List<String> data, boolean sendEmail) {

        // Efficient String joining
        String output = String.join(",", data);

        // Polymorphism instead of hardcoded conditions
        formatter.format(output);

        // Dependency injection instead of static EmailClient
        if (sendEmail) {
            notifier.send(output);
        }
    }
}
