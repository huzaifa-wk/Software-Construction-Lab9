/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uet.construction.lab09_softwaremaintenance;

import java.math.BigDecimal;

public class BankTransferDemo {

    public static void main(String[] args) {

        System.out.println("=== TEST 1: NEGATIVE AMOUNT ===");

        try {
            BankTransfer transfer = new BankTransfer(
                    "ACC-1001",
                    "ACC-2002",
                    new BigDecimal("-500")
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("\n=== TEST 2: NULL ACCOUNT ===");

        try {
            BankTransfer transfer = new BankTransfer(
                    null,
                    "ACC-2002",
                    new BigDecimal("500")
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("\n=== VALIDATION TESTS COMPLETED ===");
    }
}
