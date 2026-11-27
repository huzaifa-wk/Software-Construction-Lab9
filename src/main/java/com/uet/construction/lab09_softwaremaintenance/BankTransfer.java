/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uet.construction.lab09_softwaremaintenance;

import java.math.BigDecimal;
import java.util.Objects;

public record BankTransfer(
        String fromAccount,
        String toAccount,
        BigDecimal amount
        ) {

    public BankTransfer {

        Objects.requireNonNull(fromAccount,
                "From account cannot be null");

        Objects.requireNonNull(toAccount,
                "To account cannot be null");

        Objects.requireNonNull(amount,
                "Amount cannot be null");

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Transfer amount must be strictly positive");
        }
    }
}
