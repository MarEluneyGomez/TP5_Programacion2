package com.mycompany.tp5;

public class Persona {
    private String nombre;
    private int dni;
    private Pasaporte pasaporte;

    public Persona(String nombre, int dni, Pasaporte pasaporte){
        this.nombre = nombre;
        this.dni = dni;
        this.setPasaporte(pasaporte); 
    }

    public void setPasaporte(Pasaporte pasaporte) {
        this.pasaporte = pasaporte;
        if (pasaporte != null && pasaporte.getTitular() != this) { 
            pasaporte.setTitular(this); 
        }
    }

    public Pasaporte getPasaporte() {
        return pasaporte;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDni() {
        return dni;
    }
    
    @Override
    public String toString() {
    return "Persona: " + nombre + " (DNI: " + dni + ")";
    }

}
