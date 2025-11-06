package gerenciamentoFuncionario.Main;

import gerenciamentoFuncionario.Entities.Desenvolvedor;
import gerenciamentoFuncionario.Entities.Funcionario;
import gerenciamentoFuncionario.Entities.Gerente;

public class MainGerenciamento {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("João", "999.888.777-66", 5000);
        Gerente gerente = new Gerente("Maria", "111.222.333-44", 20000, "Juridico", 10);
        Desenvolvedor desenvolvedor = new Desenvolvedor("Daniel",  "444.555.666-77", 7000, "Java", 1200);

        System.out.println("Sistema de Gerenciamento de Funcionários");
        System.out.println(funcionario);
        System.out.println("");
        System.out.println(gerente);
        System.out.println("");
        System.out.println(desenvolvedor);
        }
}
