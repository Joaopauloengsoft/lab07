package ecommerce;

public class Eletronico extends Produto {
    private String marca;
    private String voltagem;

    public Eletronico(String nome, double preco, String codigoBarras, String marca, String voltagem) {
        super(nome, preco, codigoBarras); // Envia os dados comuns para a classe pai
        this.marca = marca;
        this.voltagem = voltagem;
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes(); // Chama o método da classe pai primeiro para mostrar nome, preço, etc.
        System.out.println("Categoria: Eletrônico");
        System.out.println("Marca: " + marca);
        System.out.println("Voltagem: " + voltagem);
    }
}