package gestaoVeicular;

public class Veiculo {
    private String marca;
    private String modelo;
    private int ano;
    private double precoDiaria;

    public Veiculo(String marca, String modelo, int ano, double precoDiaria) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.precoDiaria = precoDiaria;
    }

    public double calcularCustoLocacao(int dias) {
        return dias * this.precoDiaria;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public double getPrecoDiaria() {
        return precoDiaria;
    }
}