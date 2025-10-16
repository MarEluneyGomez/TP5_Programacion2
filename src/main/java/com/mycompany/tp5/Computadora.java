/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Computadora {
    private String marca;
    private int numeroSerie;
    private PlacaMadre placaMadre;
    private Propietario propietario;
    
    public Computadora(String marca, int numeroSerie, PlacaMadre placaMadre, Propietario propietario){
    this.marca = marca;
    this.numeroSerie = numeroSerie;
    this.placaMadre = new PlacaMadre(placaMadre);
    this.setPropietario(propietario); 
    }

    public Propietario getPropietario() {
        return propietario;
    }
    
    
    public void setPropietario(Propietario propietario){
    this.propietario = propietario;
    if (propietario != null && propietario.getComputadora() != this){
        propietario.setComputadora(this);
        }
    }

    public String getMarca() {
        return marca;
    }
    
     @Override
    public String toString() {
        return "Marca: " + marca 
               + ", Número de serie: " + numeroSerie 
               + ", Placa Madre: " + placaMadre
               + ", Propietario: " + (propietario != null ? propietario.getNombre() : "Sin titular");
    
}
}
