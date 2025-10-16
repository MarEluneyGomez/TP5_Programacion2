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
public class TarjetaDeCredito {
    private int numero;
    private LocalDate fechaVencimiento;
    private Cliente cliente;
    private Banco banco;
    
    public TarjetaDeCredito(int numero, LocalDate fecha, Cliente cliente, Banco banco){
    this.numero = numero;
    this.fechaVencimiento = fecha;
    this.setCliente(cliente);
    this.banco = banco;}
    
    public Cliente getCliente() { 
        return cliente; 
    }
    
    public void setCliente(Cliente cliente){
        this.cliente = cliente;
        if (cliente!= null && cliente.getTarjetaDeCredito() != this){ 
            cliente.setTarjetaDeCredito(this);
        }
    }

    public Banco getBanco() {
        return banco;
    }
    
    
    
    @Override
    public String toString() {
        return "Numero: " + numero 
               + ", Fecha de Vencimineto: " + fechaVencimiento
               + ", Cliente: " + (cliente != null ? cliente.getNombre() : "Sin titular")
               + ", banco: " + banco;
    }

}
