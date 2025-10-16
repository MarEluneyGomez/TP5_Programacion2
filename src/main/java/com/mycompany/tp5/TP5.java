/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tp5;
import java.time.LocalDate;

/**
 *
 * @author elune
 */
public class TP5 {

    public static void main(String[] args) {
        //PUNTO 1
        
        Foto foto1 = new Foto("perfil_maria.jpg", "jpg");
        Persona maria = new Persona("María López", 12345678, null);

        Pasaporte pasaporte1 = new Pasaporte(
                "A123456",
                LocalDate.of(2023, 5, 12),
                foto1, 
                maria);

        System.out.println("Punto 1");
        System.out.println(foto1);                  
        System.out.println(maria);    
        System.out.println(pasaporte1); 
        System.out.println("----------"); 
        
        //PUNTO 2
        
        Bateria bateria1 = new Bateria("A", 4000);

        Celular celular1 = new Celular("1111", "Samsung", "S21", bateria1, null);
        Usuario usuario1 = new Usuario("Juan Perez", 11111111, celular1);

        System.out.println("Punto 2");
        System.out.println(bateria1);                  
        System.out.println(celular1);    
        System.out.println(usuario1);
        System.out.println("----------");
        
        //PUNTO 3
        
        Autor autor1 = new Autor("Gabriel García Márquez", "Colombia");
        Editorial editorial1 = new Editorial("Sudamericana", "123 direccion");
        Libro libro1 = new Libro("Cien años de soledad", "1234567890", autor1, editorial1);

        System.out.println("Punto 3");
        System.out.println(autor1);
        System.out.println(editorial1);
        System.out.println(libro1);
        System.out.println("----------");
        
        //PUNTO 4
        
        Banco banco1 = new Banco("Banco La Costa", 111111);
        Cliente cliente1 = new Cliente("Juan Perez", 11111111, null);
        TarjetaDeCredito TarjetaDeCredito1 = new TarjetaDeCredito(1234, LocalDate.of(2023, 5, 12), cliente1, banco1);

        System.out.println("Punto 4");
        System.out.println(banco1);
        System.out.println(cliente1);
        System.out.println(TarjetaDeCredito1);
        System.out.println("----------");
        
        //PUNTO 5
        
        PlacaMadre placaMadre1 = new PlacaMadre("Asus", "B-630");
        Computadora computadora1 = new Computadora("Lenovo", 11111111, placaMadre1, null);
        Propietario Propietario1 = new Propietario("Juan Perez", 11111111, computadora1);

        System.out.println("Punto 5");
        System.out.println(placaMadre1);
        System.out.println(computadora1);
        System.out.println(Propietario1);
        System.out.println("----------");
        
        //PUNTO 6
        
        Mesa mesa1 = new Mesa(2, 6);
        ClienteResto clienteResto1 = new ClienteResto("Juan Perez", 11111111);
        Reserva reserva1 = new Reserva(LocalDate.of(2023, 5, 12), "11:00", clienteResto1, mesa1);
        
        System.out.println("Punto 6");
        System.out.println(mesa1);
        System.out.println(clienteResto1);
        System.out.println(reserva1);
        System.out.println("----------");
        
        //PUNTO 7
        
        Motor motor1 = new Motor("V8", 11111);
        Vehiculo vehiculo1 = new Vehiculo("AB1234CD", "Clio", motor1, null);
        Conductor conductor1 = new Conductor("Juna Perez", "B", vehiculo1);
        

        System.out.println("Punto 7");
        System.out.println(motor1);
        System.out.println(vehiculo1);
        System.out.println(conductor1);
        System.out.println("----------");
        
        //PUNTO 8
        UsuarioFirma usuarioFirma1 = new UsuarioFirma("Juan Perez", "juan.perez@hotmail.com");
        FirmaDigital firma1 = new FirmaDigital("1234ABC", LocalDate.of(2023, 5, 12), usuarioFirma1);
        Documento documento1 = new Documento("Contrato de Trabajo", "pautas de contratacion", firma1);
        

        System.out.println("Punto 8");
        System.out.println(usuarioFirma1);
        System.out.println(firma1);
        System.out.println(documento1);
        System.out.println("----------");
        
        //PUNTO 9
        
        Paciente paciente1 = new Paciente("Juan Perez", "OSDE");
        Profesional profesional1 = new Profesional("Pable Garcia", "oftalmologo");
        CitaMedica citaMedica1 = new CitaMedica(LocalDate.of(2023, 5, 12), "10:00", paciente1, profesional1);
        

        System.out.println("Punto 9");
        System.out.println(paciente1);
        System.out.println(profesional1);
        System.out.println(citaMedica1);
        System.out.println("----------");
        
        //PUNTO 10
        
        ClaveSeguridad claveSeguridad1 = new ClaveSeguridad(12345, LocalDate.of(2023, 5, 12));
        CuentaBancaria cuentaBancaria1 = new CuentaBancaria("ABC1234DEF", 1000000, claveSeguridad1, null);
        Titular titular1 = new Titular("Juan Perez", 11111111, cuentaBancaria1);
        

        System.out.println("Punto 10");
        System.out.println(claveSeguridad1);
        System.out.println(cuentaBancaria1);
        System.out.println(titular1);
        System.out.println("----------");
        
        //PUNTO 11
        
        Artista artista = new Artista("Daft Punk", "Electrónica");
        Cancion cancion = new Cancion("Harder, Better, Faster, Stronger", artista);
        Reproductor reproductor = new Reproductor();
        
        
        System.out.println("Punto 11");
        reproductor.reproducir(cancion);
        System.out.println("----------");
        
        //PUNTO 12
        
        Contribuyente contrib = new Contribuyente("Juan Pérez", "20-12345678-9");
        Impuesto impuesto = new Impuesto(10000, contrib);
        Calculadora calculadora = new Calculadora();
        
        System.out.println("Punto 12");
        calculadora.calcular(impuesto);
        System.out.println("----------");
        
        //PUNTO 13
        
        UsuarioQR user = new UsuarioQR("Laura Gómez", "laura@example.com");
        GeneradorQR generador = new GeneradorQR();
        
        
        System.out.println("Punto 13");
        generador.generar("ABC123XYZ", user);
        System.out.println("----------");
        
        //PUNTO 14
        
        Proyecto proyecto = new Proyecto("Corto Animado", 12);
        EditorVideo editor = new EditorVideo();
        
        System.out.println("Punto 14");
        editor.exportar("MP4", proyecto);
        System.out.println("----------");
        
    }
    
}
