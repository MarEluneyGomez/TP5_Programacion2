/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Foto {
    private String imagen;
    private String formato;
    
    public Foto(String imagen, String formato){
    this.imagen = imagen;
    this.formato = formato;
    }
    public Foto(Foto otra) {
    if (otra != null) {
        this.imagen = otra.imagen;
        this.formato = otra.formato;
        }
    }
    
    @Override
    public String toString() {
        return "Foto: " + imagen + " (" + formato + ")";
    }

}
