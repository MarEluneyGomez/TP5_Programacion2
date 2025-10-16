/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class PlacaMadre {
    private String modelo;
    private String chipset;
    
    public PlacaMadre(String modelo, String chipset){
    this.modelo = modelo;
    this.chipset = chipset;
    }
    
    public PlacaMadre(PlacaMadre otra) {
    if (otra != null) {
        this.modelo = otra.modelo;
        this.chipset = otra.chipset;
        }
    }

    public String getModelo() {
        return modelo;
    }

    public String getChipset() {
        return chipset;
    }
    
    
}
