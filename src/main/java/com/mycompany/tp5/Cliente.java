/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Cliente {
    private String nombre;
    private int dni;
    private TarjetaDeCredito TarjetaDeCredito;
    
    public Cliente(String nombre, int dni, TarjetaDeCredito tarjetaDeCredito){
        this.nombre = nombre;
        this.dni = dni;
        this.setTarjetaDeCredito(tarjetaDeCredito);
    }
    
    public TarjetaDeCredito getTarjetaDeCredito() {
        return TarjetaDeCredito;
    }
    
    public void setTarjetaDeCredito(TarjetaDeCredito TarjetaDeCredito){
        this.TarjetaDeCredito = TarjetaDeCredito;
        if (TarjetaDeCredito!= null && TarjetaDeCredito.getCliente() != this){
            TarjetaDeCredito.setCliente(this);
        }
    }

    public String getNombre() {
        return nombre;
    }
    
    
    @Override
    public String toString() {
        return "Nombre: " + nombre 
               + ", DNI: " + dni 
               + ", Tarjeta De Credito: " + (TarjetaDeCredito != null ? TarjetaDeCredito.getBanco() : "Sin titular");
    }
}