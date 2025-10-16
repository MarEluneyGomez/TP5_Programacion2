package com.mycompany.tp5;

import java.time.LocalDate;

public class Pasaporte {
    private String numero;
    private LocalDate fechaEmision;
    private Foto foto;
    private Persona titular; 

     public Pasaporte(String numero, LocalDate fechaEmision, Foto foto, Persona titular){
        this.numero = numero; 
        this.fechaEmision = fechaEmision; 
        this.foto = new Foto(foto); 
        this.setTitular(titular); 
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
        if (titular != null && titular.getPasaporte() != this) {
            titular.setPasaporte(this);
        }
    }

    public Persona getTitular() {
        return titular;
    }

    public String getNumero() {
        return numero;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }
    
    @Override
    public String toString() {
        return "Pasaporte Nº: " + numero 
               + ", emitido: " + fechaEmision 
               + ", titular: " + (titular != null ? titular.getNombre() : "Sin titular")
               + ", " + foto;
    }

}




