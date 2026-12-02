
package ejemplo;

public class Main1 {
    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaBancaria("Alex", 200);
        CuentaBancaria cuenta2 = new CuentaBancaria();
        
        cuenta1.ingresar(100);
        
        cuenta1.mostrarSaldo();
        cuenta2.mostrarSaldo();
    }
}
