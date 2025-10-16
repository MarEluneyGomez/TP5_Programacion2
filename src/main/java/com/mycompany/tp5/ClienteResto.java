/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class ClienteResto {
    private String nombre;
    private int telefono;
    
    
    public ClienteResto(String nombre, int telefono){
    this.nombre = nombre;
    this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "ClienteResto{" + "nombre=" + nombre +
                ", telefono=" + telefono + '}';
    }
    
    
}
