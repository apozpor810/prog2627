
package ejemplo;

public class CuentaBancaria {
    String titular;
    double saldo;
    
    public CuentaBancaria(){
    
    }
    
    public CuentaBancaria(String titular, double saldo){
    this.titular = titular;
    this.saldo = saldo;
    }
    
    void ingresar(double cantidad){
        saldo += cantidad;
    }
    
    void mostrarSaldo(){
        System.out.println(titular + ": " + saldo + " euros");
    }
}
