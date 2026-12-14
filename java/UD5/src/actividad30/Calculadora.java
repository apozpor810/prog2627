
package actividad30;

public class Calculadora {
    
 public static int sumar(int num1, int num2) {
 
 return num1 + num2;
 }
 
 public static int restar(int num1, int num2) {
 
 return num1 - num2;
 }
 
 public static int multiplicar(int num1, int num2) {
 
 return num1 * num2;
 }
 
 public static double dividir(double num1, double num2) {
   if(num2 == 0) {
 System.out.println("Error, no se puede dividir entre 0");
 return -1;
 }
     
 return num1 / num2;
 }
            
}
