package geometria;

public class TesteArea {
    public static void main(String[] args) {
        System.out.println("Quadrado: " + Area.quadrado(5));
        System.out.println("Retângulo: " + Area.retangulo(3, 7));
        System.out.println("Triângulo: " + Area.triangulo(4, 6));
        System.out.println("Círculo: " + Area.circulo(3));
    }
}