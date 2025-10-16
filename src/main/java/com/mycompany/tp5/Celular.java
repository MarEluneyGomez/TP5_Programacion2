/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class Celular {
    private String imei;
    private String marca;
    private String modelo;
    private Bateria bateria;
    private Usuario usuario;
    
    public Celular(String imei,String marca, String modelo, Bateria bateria, Usuario usuario){
        this.imei = imei;
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
        this.setUsuario(usuario); 
    }
    
    public void setUsuario(Usuario usuario){
        this.usuario = usuario;
        if (usuario != null && usuario.getCelular() != this) {
                usuario.setCelular(this);
        } 
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public Usuario getUsuario() {
        return usuario;
    }
    
    @Override
    public String toString() {
        return "Imei: "+ imei 
               + " Marca: " + marca 
               + ", modelo: " + modelo 
               + ", bateria: " + bateria
               + ", usuario: " + ((usuario != null) ? usuario.getNombre() : "Sin asignar");
    }
}
