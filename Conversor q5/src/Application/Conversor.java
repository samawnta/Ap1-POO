package Application;

public class Conversor {
    public static double celsiusParaFahrenheit(double celsius){
        return (9.0 / 5.0) * celsius + 32.0;
    }
    public static double fahrenheitParaCelsius(double fahrenheit){
        return (fahrenheit - 32)/1.8;
    }
    public static double celsiusParaKelvin(double celsius){
        return celsius + 273;
    }
    public static double kelvinParaCelsius(double kelvin){
        return kelvin - 273;
    }
    public static double kelvinParaFahrenheit(double kelvin){
        double celsius = kelvinParaCelsius(kelvin);
        return celsiusParaFahrenheit(celsius);
    }
    public static double fahrenheitParaKelvin(double fahrenheit){
        double celsius = fahrenheitParaCelsius(fahrenheit);
        return celsiusParaKelvin(celsius);
    }
}
