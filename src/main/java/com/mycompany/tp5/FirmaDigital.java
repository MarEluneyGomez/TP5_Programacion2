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
public class FirmaDigital {
    private String codigoHash;
    private LocalDate fecha;
    private UsuarioFirma usuario;

    public FirmaDigital(String codigoHash, LocalDate fecha, UsuarioFirma usuario) {
        this.codigoHash = codigoHash;
        this.fecha = fecha;
        this.usuario = usuario;
    }
    
    public FirmaDigital(FirmaDigital otra) {
    if (otra != null) {
        this.codigoHash = codigoHash;
        this.fecha = fecha;
        this.usuario = usuario;
        }
    }

    @Override
    public String toString() {
        return "FirmaDigital{" + "codigoHash=" + codigoHash 
                + ", fecha=" + fecha 
                + ", usuario=" + usuario + '}';
    }
    
    

    
    
}
