package AULA003_02;

public class Cliente {
    private String nome;
    private ContaCorrente conta;   // agregação: pode ser null

    public Cliente(String nome) {
        this.nome  = nome;
        this.conta = null;          // existe sem conta
    }

    public String getNome() { return nome; }

    public ContaCorrente getConta() { return conta; }

    // Recebe uma ContaCorrente já existente — passagem por referência
    public void setConta(ContaCorrente conta) {
        this.conta = conta;
        System.out.println("Cliente '" + nome + "' vinculado à conta " + conta.getNumeroConta());
    }

    public void exibirSaldo() {
        if (conta == null) {
            System.out.println(nome + " não possui conta vinculada.");
        } else {
            System.out.println(nome + " → Saldo: R$"
                    + String.format("%.2f", conta.getSaldo()));
        }
    }

    @Override
    public String toString() {
        String numConta = (conta != null) ? String.valueOf(conta.getNumeroConta()) : "sem conta";
        return "Cliente{nome='" + nome + "', conta=" + numConta + "}";
    }
}
