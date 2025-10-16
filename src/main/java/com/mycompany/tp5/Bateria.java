/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Bateria {
    private String modelo;
    private int capacidad;
    
    public Bateria(String modelo, int capacidad){
        this.modelo = modelo;
        this.capacidad = capacidad;
    }
     @Override
    public String toString() {
        return "Modelo: " + modelo 
               + ", bateria: " + capacidad
               + "mAh" ;}
}
