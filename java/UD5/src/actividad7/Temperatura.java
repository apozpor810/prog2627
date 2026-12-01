package actividad7;

public class Temperatura {

    double celsius;
    String unidadMedida;

    void mostrarTemperatura() {
        System.out.println(celsius + unidadMedida);
        System.out.println(celsius + " es una temperatura negativa?");
        System.out.println(esTemperaturaNegativa());
        System.out.println("En grados Fahrenheit " + convertirAFahrenheit());
    }

    boolean esTemperaturaNegativa() {
        boolean temNeg = false;
        if (celsius < 0) {
            temNeg = true;
        }
        return temNeg;
    }

    double convertirAFahrenheit() {
        double resultado = celsius * 9/5 + 32;        
        return resultado;
    }
}
