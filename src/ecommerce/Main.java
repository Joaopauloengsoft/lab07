package ecommerce;

public class Main {
    public static void main(String[] args) {
        Eletronico tv = new Eletronico("Smart TV 55\"", 2500.00, "789111222", "Samsung", "Bivolt");
        Livro livro = new Livro("O Senhor dos Anéis", 150.00, "978-3-16-148410-0", "J.R.R. Tolkien", "9788595084742");
        Roupa camiseta = new Roupa("Camiseta Básica", 49.90, "123456789", "M", "100% Algodão");

        tv.exibirDetalhes();
        System.out.println();

        livro.exibirDetalhes();
        System.out.println();

        camiseta.exibirDetalhes();
    }
}