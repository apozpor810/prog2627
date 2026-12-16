/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad32;

/**
 *
 * @author Cristineya
 */
public class UtilidadesMatematicas {

    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static boolean esPositivo(int numero) {
        return numero > 0;
    }

    public static boolean esMultiplo(int numero, int divisor) {
        if (divisor == 0) {
            return false;
        }
        return numero % divisor == 0;
    }

    public static int mayor(int a, int b) {
        if (a >= b) {
            return a;
        } else {
            return b;
        }
    }
}
