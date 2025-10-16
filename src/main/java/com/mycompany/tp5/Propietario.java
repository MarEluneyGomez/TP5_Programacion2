/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Propietario {
    private String nombre;
    private int dni;
    private Computadora computadora;
    
    public Propietario(String nombre, int dni, Computadora computadora){
    this.nombre= nombre;
    this.dni= dni;
    this.setComputadora(computadora);
    }
    
    public void setComputadora(Computadora computadora){
    this.computadora = computadora;
    if (computadora != null && computadora.getPropietario() != this){
        computadora.setPropietario(this);
        }
    }

    public Computadora getComputadora() {
        return computadora;
    }

    public String getNombre() {
        return nombre;
    }
    
    
    
    @Override
    public String toString() {
        return "Nombre: " + nombre 
               + ", dni: " + dni 
               + ", Computadora " + (computadora != null ? computadora.getMarca() : "Sin titular");
    }
}
