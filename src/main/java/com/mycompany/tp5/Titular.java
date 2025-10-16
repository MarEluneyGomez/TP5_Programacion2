package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Titular {
    private String nombre;
    private int dni;
    private CuentaBancaria cuentaBancaria;

    public Titular(String nombre, int dni, CuentaBancaria cuentaBancaria) {
        this.nombre = nombre;
        this.dni = dni;
        this.setCuentaBancaria(cuentaBancaria); 
    }
    

    public void setCuentaBancaria(CuentaBancaria cuentaBancaria){
        this.cuentaBancaria = cuentaBancaria;
        if (cuentaBancaria!= null && cuentaBancaria.getTitular() != this){ 
            cuentaBancaria.setTitular(this);
        }
    }

    public CuentaBancaria getCuentaBancaria() {
        return cuentaBancaria;
    }

    public String getNombre() {
        return nombre;
    }
    

    @Override
    public String toString() {
        return "CuentaBancaria{" + "Nombre" + nombre + 
                ", DNI=" + dni + 
                ", Cuenta Bancaria=" + cuentaBancaria  + (cuentaBancaria != null ? cuentaBancaria.getCbu() : "Sin titular") + '}';
    }
    
}
