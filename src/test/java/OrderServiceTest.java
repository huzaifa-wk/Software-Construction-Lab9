/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uet.construction.lab09_softwaremaintenance;

import com.uet.construction.lab09.softwaremaintenance.OrderService;
import com.uet.construction.lab09.softwaremaintenance.VipDiscount;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderServiceTest {

    @Test
    void calculateTotal_appliesVipDiscount_withoutTouchingDatabase() {

        // ARRANGE
        VipDiscount vipDiscount = new VipDiscount();
        OrderService orderService = new OrderService(vipDiscount);
        double originalTotal = 100.0;

        // ACT
        double actualTotal = orderService.calculateTotal(originalTotal);

        // ASSERT
        assertEquals(90.0, actualTotal, 0.001);
    }
}
