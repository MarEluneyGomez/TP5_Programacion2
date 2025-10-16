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
public class Reserva {
    private LocalDate fecha;
    private String hora;
    private ClienteResto cliente;
    private Mesa mesa;
    
    public Reserva(LocalDate fecha, String hora, ClienteResto cliente, Mesa mesa){
    this.fecha = fecha;
    this.hora = hora;
    this.cliente = cliente;
    this.mesa = mesa;
    }
    
    @Override
    public String toString() {
        return "Fecha : " + fecha 
               + ", Hora: " + hora 
               + ", Cliente: " + cliente
               + ", Mesa" + mesa;
    }
}
