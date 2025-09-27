package Application;

public class Quadrado {
    private double lado;

    public void setLado(double lado) {
        if (lado < 0)
        throw new RuntimeException("Lado Invalido");
        this.lado = lado;
    }

    public double area() {
        return lado * lado;
    }
}
