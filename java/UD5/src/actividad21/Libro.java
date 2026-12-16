/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad21;

/**
 *
 * @author Cristineya
 */
public class Libro {
    String titulo;
    String autor;
    int numeroPaginas;

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = 100;
    }

    public Libro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    public void mostrarInformacion() {
        System.out.println("Título: " + titulo
                + " | Autor: " + autor
                + " | Páginas: " + numeroPaginas);
    }
}
