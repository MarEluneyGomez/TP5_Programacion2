/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class CuentaBancaria {
    private String cbu;
    private double saldo;
    private ClaveSeguridad claveSeguridad;
    private Titular titular;

    public CuentaBancaria(String cbu, double saldo, ClaveSeguridad claveSeguridad, Titular titular) {
        this.cbu = cbu;
        this.saldo = saldo;
        this.claveSeguridad = new ClaveSeguridad(claveSeguridad);
        this.setTitular(titular);
    }
    
    public void setTitular(Titular titular){
        this.titular = titular;
        if (titular!= null && titular.getCuentaBancaria() != this){ 
            titular.setCuentaBancaria(this);
        }
    }
        
    public Titular getTitular() {
        return titular;
    } 

    public String getCbu() {
        return cbu;
    }
    

    @Override
public String toString() {
    return "CuentaBancaria{" + "cbu=" + cbu + 
            ", saldo=" + saldo + 
            ", claveSeguridad=" + claveSeguridad + 
            ", titular=" + (titular != null ? titular.getNombre() : "Sin titular") + '}';
}
    
    
    
    
}

    
