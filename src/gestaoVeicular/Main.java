package gestaoVeicular;

public class Main {
    public static void main(String[] args) {
        // Instanciando Carro
        Carro meuCarro = new Carro("Ford", "Ka", 2021, 100.0, 4, "Flex");

        // Instanciando Moto
        Moto minhaMoto = new Moto("Yamaha", "Fazer", 2022, 60.0, 250, "Elétrica");

        // -- Testando Carro --
        System.out.println("=== Detalhes do Carro ===");
        // Usando os getters para exibir os dados, já que os atributos são privados
        System.out.println("Veículo: " + meuCarro.getMarca() + " " + meuCarro.getModelo());
        System.out.println("Portas: " + meuCarro.getNumeroPortas());

        int diasCarro = 5;
        System.out.printf("Custo para %d dias: R$ %.2f%n\n", diasCarro, meuCarro.calcularCustoLocacao(diasCarro));

        // -- Testando Moto --
        System.out.println("=== Detalhes da Moto ===");
        System.out.println("Veículo: " + minhaMoto.getMarca() + " " + minhaMoto.getModelo());
        System.out.println("Cilindrada: " + minhaMoto.getCilindrada() + "cc");

        int diasMoto = 3;
        System.out.printf("Custo para %d dias: R$ %.2f%n", diasMoto, minhaMoto.calcularCustoLocacao(diasMoto));
    }
}
