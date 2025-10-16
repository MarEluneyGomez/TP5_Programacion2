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
public class CitaMedica {
    private LocalDate fecha;
    private String hora;
    private Paciente paciente;
    private Profesional profesional;

    public CitaMedica(LocalDate fecha, String hora, Paciente paciente, Profesional profesional) {
        this.fecha = fecha;
        this.hora = hora;
        this.paciente = paciente;
        this.profesional = profesional;
    }

    @Override
    public String toString() {
        return "CitaMedica{" + "fecha=" + fecha 
                + ", hora=" + hora 
                + ", paciente=" + paciente 
                + ", profesional=" + profesional + '}';
    }
    
    
}
