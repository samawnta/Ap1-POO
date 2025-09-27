import Application.Quadrado;

public class App {
    public static void main(String[] args) throws Exception {
        Quadrado quad = new Quadrado();
        quad.setLado(1.5);
        System.out.println(quad.area());
    }
}