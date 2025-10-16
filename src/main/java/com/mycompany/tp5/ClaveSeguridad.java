/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;
import java.time.LocalDate;

/**
 *
 * @author elune
 */
public class ClaveSeguridad {
    private int codigoSeguridad;
    private LocalDate ultimaModificacion;

    public ClaveSeguridad(int codigoSeguridad, LocalDate ultimaModificacion) {
        this.codigoSeguridad = codigoSeguridad;
        this.ultimaModificacion = ultimaModificacion;
    }
    
    public ClaveSeguridad(ClaveSeguridad otra) {
        if (otra != null) {
            this.codigoSeguridad = codigoSeguridad;
            this.ultimaModificacion = ultimaModificacion;
        }
    }

    @Override
    public String toString() {
        return "ClaveSeguridad{" + "codigoSeguridad=" + codigoSeguridad + 
                ", ultimaModificacion=" + ultimaModificacion + '}';
    }
    
    
}
