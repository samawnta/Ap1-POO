import java.util.Scanner;

import Application.Circulo;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Circulo circulo = new Circulo();

        System.out.println("Digite o valor do raio: ");
        double raio = sc.nextDouble();
        circulo.setRaio(raio);

        System.out.printf("%.2f\n", circulo.calcularAreaCircunferencia());
        
        sc.close();
    }
}
