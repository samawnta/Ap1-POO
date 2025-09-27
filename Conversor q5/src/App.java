import Application.Conversor;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("0 °C = " + Conversor.celsiusParaFahrenheit(0) + " °F");
        System.out.println("0 °C = " + Conversor.celsiusParaKelvin(0) + " K");
        System.out.println("100 °F = " + Conversor.fahrenheitParaCelsius(100) + " °C");
        System.out.println("300 K = " + Conversor.kelvinParaCelsius(300) + " °C");
        System.out.println("32 °F = " + Conversor.fahrenheitParaKelvin(32) + " K");
        System.out.println("273 K = " + Conversor.kelvinParaFahrenheit(273) + " °F");
    }
}
