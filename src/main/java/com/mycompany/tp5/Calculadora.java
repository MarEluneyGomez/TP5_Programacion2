/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Calculadora {
    public void calcular(Impuesto impuesto) {
        double total = impuesto.getMonto() * 1.21;  // Ejemplo: sumamos 21% de IVA
        System.out.println("Calculando impuesto de " + impuesto.getContribuyente().getNombre() +
                           " (CUIL: " + impuesto.getContribuyente().getCuil() + ")");
        System.out.println("Monto con IVA: $" + total);
    }
}
