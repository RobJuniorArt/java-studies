package AULA003_02;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
    private List<ContaCorrente> contas;   // composição: contas vivem dentro do Banco
    private int proximoNumero;

    public Banco(String nome) {
        this.nome           = nome;
        this.contas         = new ArrayList<>();
        this.proximoNumero  = 1001;
    }

    // Banco instancia e registra a ContaCorrente — nunca criada fora dele
    public ContaCorrente abrirConta(String titular) {
        ContaCorrente nova = new ContaCorrente(titular, 0.0, proximoNumero++);
        contas.add(nova);
        System.out.println("Conta aberta: " + nova);
        return nova;
    }

    public void listarContas() {
        System.out.println("\n=== Contas do " + nome + " ===");
        for (ContaCorrente c : contas) {
            System.out.println("  " + c);
        }
    }

}
 