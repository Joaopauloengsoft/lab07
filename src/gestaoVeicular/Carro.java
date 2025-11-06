package gestaoVeicular;

public class Carro extends Veiculo {
    private int numeroPortas;
    private String tipoCombustivel;

    // Construtor
    public Carro(String marca, String modelo, int ano, double precoDiaria, int numeroPortas, String tipoCombustivel) {
        super(marca, modelo, ano, precoDiaria); // Chama o construtor da superclasse Veiculo
        this.numeroPortas = numeroPortas;
        this.tipoCombustivel = tipoCombustivel;
    }

    // Getters específicos de Carro
    public int getNumeroPortas() {
        return numeroPortas;
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }
}