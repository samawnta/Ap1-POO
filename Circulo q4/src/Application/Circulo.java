package Application;

public class Circulo {
    private double raio;

    public double calcularAreaCircunferencia() {
        return Math.PI * raio * raio;
    }
    public double getRaio () {
        return raio;
    }
    public void setRaio(double raio) {
        this.raio = raio;
    }

}
