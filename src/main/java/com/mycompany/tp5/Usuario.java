package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Usuario {
    private String nombre;
    private int dni;
    private Celular celular;
    
    public Usuario(String nombre, int dni, Celular celular){
    this.nombre = nombre;
    this.dni = dni;
    this.setCelular(celular); 
    }
    
    public void setCelular(Celular celular){
        this.celular = celular;
        if (celular != null && celular.getUsuario() != this) {
                celular.setUsuario(this);
        }
    }

    public String getNombre() {
        return nombre;
    }

    public int getDni() {
        return dni;
    }

    public Celular getCelular() {
        return celular;
    }
    
     @Override
    public String toString() {
        return "Nombre: " + nombre 
               + ", DNI: " + dni 
               + ", celular: " + celular;}
}
