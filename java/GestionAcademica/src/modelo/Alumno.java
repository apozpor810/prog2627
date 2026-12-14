package modelo;

import java.util.Scanner;
import static utilidades.CalculadoraNotas.calcularMedia;

public class Alumno {

    private String nombre;
    private double nota;

    public Alumno() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese su nombre");
        String nomb = sc.nextLine();

        System.out.println("Ingresa Nota 1");
        double nota1 = sc.nextDouble();
        System.out.println("Ingresa Nota 2");
        double nota2 = sc.nextDouble();
        System.out.println("Ingresa Nota 3");
        double nota3 = sc.nextDouble();

        this.nombre = nomb;
        this.nota = calcularMedia(nota1, nota2, nota3);
    }

    public String getNombre() {
        return nombre;
    }

    public double getNota() {
        return nota;
    }

    public void mostrarInformacion() {
        
        int notaFija = (int) nota;
        System.out.println(getNombre());
        System.out.println(getNota());
        
        if (notaFija >= 5) {
            System.out.println("Este alumno esta aprobado");
        } else {
            System.out.println("Este alumno esta suspenso");
        }
    }
}
