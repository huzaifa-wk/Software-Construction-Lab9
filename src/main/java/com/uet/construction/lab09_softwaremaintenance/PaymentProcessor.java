/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uet.construction.lab09.softwaremaintenance;

public class PaymentProcessor {

    public void charge(String txId, double amount) {

        try {
            System.out.println(
                    "[TraceID: " + txId
                    + "] Processing payment of $" + amount
            );

            System.out.println("Payment processed successfully.");

        } finally {

            System.out.println(
                    "[TraceID: " + txId + "] Context Cleared"
            );
        }
    }
}
