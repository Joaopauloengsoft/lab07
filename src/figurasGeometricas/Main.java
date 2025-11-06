package figurasGeometricas;

public class Main {
    public static void main(String[] args) {

        Circulo circulo = new Circulo(5.0); // Raio de 5
        Retangulo retangulo = new Retangulo(4.0, 6.0); // Largura 4, Altura 6

        Triangulo triangulo = new Triangulo(3.0, 4.0, 3.0, 4.0, 5.0);

        System.out.println("=== Resultados Geométricos ===\n");

        System.out.println(">> Círculo (Raio 5)");
        System.out.printf("Área: %.2f%n", circulo.calcularArea());
        System.out.printf("Perímetro: %.2f%n\n", circulo.calcularPerimetro());

        System.out.println(">> Retângulo (4x6)");
        System.out.printf("Área: %.2f%n", retangulo.calcularArea());
        System.out.printf("Perímetro: %.2f%n\n", retangulo.calcularPerimetro());

        System.out.println(">> Triângulo (Base 3, Altura 4, Lados 3,4,5)");
        System.out.printf("Área: %.2f%n", triangulo.calcularArea());
        System.out.printf("Perímetro: %.2f%n", triangulo.calcularPerimetro());
    }
}