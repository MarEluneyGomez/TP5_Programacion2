package com.mycompany.tp5;


public class Libro {
    private String titulo;
    private String isbn;
    private Autor autor; //asociacion unidireccional
    private Editorial editorial; //Agregacion
    
    public Libro(String titulo, String isbn, Autor autor, Editorial editorial){
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
        this.editorial = editorial;
    }
    

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    @Override
    public String toString() {
        return "Tituloº: " + titulo 
               + ", isbn: " + isbn 
               + ", autor: " + autor
               + ", editorial" + editorial;
    }
    
}
