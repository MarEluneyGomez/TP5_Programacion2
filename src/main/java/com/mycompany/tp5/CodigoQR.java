/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5;

/**
 *
 * @author elune
 */
public class CodigoQR {
    private String valor;
    private UsuarioQR usuario;

    public CodigoQR(String valor, UsuarioQR usuario) {
        this.valor = valor;
        this.usuario = usuario;
    }

    public String getValor() {
        return valor;
    }

    public UsuarioQR getUsuario() {
        return usuario;
    }

    public void mostrarInfo() {
        System.out.println("Código QR generado: " + valor +
                           " | Usuario: " + usuario.getNombre() +
                           " (" + usuario.getEmail() + ")");
    }
}
