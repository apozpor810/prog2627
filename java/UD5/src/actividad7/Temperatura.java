package actividad7;

public class Temperatura {
    double celsius;
    String unidad;

    void mostrarTemperatura() {
        System.out.println("Temperatura: " + celsius + " " + unidad);
    }

    boolean esTemperaturaNegativa() {
        return celsius < 0;
    }

    double convertirAFahrenheit() {
        return (celsius * 9.0 / 5.0) + 32;
    }
}
