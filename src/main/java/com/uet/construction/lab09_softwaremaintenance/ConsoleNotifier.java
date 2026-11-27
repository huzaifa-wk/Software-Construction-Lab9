/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uet.construction.lab09_softwaremaintenance;

public class ConsoleNotifier implements Notifier {

    @Override
    public void send(String message) {
        System.out.println("Sending Email to admin@company.com: " + message);
    }
}
