/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uet.construction.lab09.softwaremaintenance;

public class PaymentDemo {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        System.out.println("=== PAYMENT PROCESSING ===");

        processor.charge("TXN-1001", 2500.00);

        System.out.println("\n=== SECOND PAYMENT ===");

        processor.charge("TXN-1002", 5000.00);
    }
}
