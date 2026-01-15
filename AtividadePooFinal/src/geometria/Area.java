package geometria;

		final class Area {
    public static final double PI = 3.14159;
    
    public static final double quadrado(double lado) {
        return lado * lado;
    }
    
    public static final double retangulo(double base, double altura) {
        return base * altura;
    }
    
    public static final double triangulo(double base, double altura) {
        return (base * altura) / 2;
    }
    
    public static final double circulo(double raio) {
        return PI * raio * raio;
    }
}

public class Teste {
    public static void main(String[] args) {
        System.out.println("Quadrado: " + Area.quadrado(5));
        System.out.println("Retângulo: " + Area.retangulo(3, 4));
        System.out.println("Triângulo: " + Area.triangulo(6, 3));
        System.out.println("Círculo: " + Area.circulo(2));
    }
}