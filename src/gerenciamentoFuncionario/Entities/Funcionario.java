package gerenciamentoFuncionario.Entities;

public class Funcionario {
    private String nome;
    private String cpf;
    private double salarioBase;

    public Funcionario(){
        this.nome = "";
        this.cpf = "";
        this.salarioBase = 0;
    }

    public Funcionario(String nome, String cpf, double salarioBase) {
        this.nome = nome;
        this.cpf = cpf;
        this.salarioBase = salarioBase;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double calcularSalarioTotal(){
        return this.salarioBase;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                "\nCPF: " + cpf +
                "\nSalario Base: " + salarioBase;
    }
}
