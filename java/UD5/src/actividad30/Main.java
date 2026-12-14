
package actividad30;

import java.util.Scanner;

public class Main {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese el primer numero");
        int num1 = sc.nextInt();
        System.out.println("Ingrese el segundo numero");
        int num2 = sc.nextInt();
        
        System.out.println(Calculadora.sumar(num1, num2));
        System.out.println(Calculadora.restar(num1, num2));
        System.out.println(Calculadora.multiplicar(num1, num2));
        System.out.println(Calculadora.dividir(num1, num2));
    }
 
}
