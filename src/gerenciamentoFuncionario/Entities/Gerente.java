package gerenciamentoFuncionario.Entities;

public class Gerente extends Funcionario {
    private String departamento;
    private double bonificacaoPercentual;

    public Gerente() {
        super();
        this.departamento = "";
        this.bonificacaoPercentual = 0;
    }

    public Gerente(String departamento, double bonificacaoPercentual) {
        this.departamento = departamento;
        this.bonificacaoPercentual = bonificacaoPercentual;
    }

    public Gerente(String nome, String cpf, double salarioBase, String departamento, double bonificacaoPercentual) {
        super(nome, cpf, salarioBase);
        this.departamento = departamento;
        this.bonificacaoPercentual = bonificacaoPercentual;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double getBonificacaoPercentual() {
        return bonificacaoPercentual;
    }

    public void setBonificacaoPercentual(double bonificacaoPercentual) {
        this.bonificacaoPercentual = bonificacaoPercentual;
    }

    @Override
    public double calcularSalarioTotal(){
        double aumento = this.getSalarioBase() * (this.bonificacaoPercentual/100);
        return this.getSalarioBase() + aumento;
    }

    @Override
    public String toString() {
        return "Nome: " + super.getNome() +
                "\nCPF: " + super.getCpf() +
                "\nDepartamento: " + departamento +
                "\nSalario Base: " + super.getSalarioBase() +
                "\nBonificacao Percentual: " + bonificacaoPercentual +"%" +
                "\nSalario Total: " + calcularSalarioTotal();
    }
}
