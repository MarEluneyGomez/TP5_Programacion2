/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Profesional {
    private String nonbre;
    private String especialidad;

    public Profesional(String nonbre, String especialidad) {
        this.nonbre = nonbre;
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "Profesional{" + "nonbre=" + nonbre 
                + ", especialidad=" + especialidad + '}';
    }
    
    
    
    
}
