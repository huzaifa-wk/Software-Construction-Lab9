/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uet.construction.lab09.softwaremaintenance;

public class OrderService {

    private final VipDiscount vipDiscount;

    public OrderService(VipDiscount vipDiscount) {
        this.vipDiscount = vipDiscount;
    }

    public double calculateTotal(double total) {
        return vipDiscount.applyDiscount(total);
    }
}
