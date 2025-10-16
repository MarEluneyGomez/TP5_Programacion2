/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Banco {
    private String nombre;
    private int cuit;
    
    public Banco(String nombre, int cuit){
    this.nombre = nombre;
    this.cuit = cuit;
    }
    
    @Override
    public String toString() {
        return "Nombre: " + nombre 
               + ", CUIT: " + cuit;
    }
}
