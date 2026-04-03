package AULA003_02;

public class Main {
    public static void main(String[] args) {

        // ── 1. Instanciar Banco e abrir duas contas (composição) ──
        Banco banco = new Banco("Banco POO");

        ContaCorrente conta1 = banco.abrirConta("Alice");
        ContaCorrente conta2 = banco.abrirConta("Bruno");

        // ── 2. Realizar depósito e saque ──
        System.out.println("\n--- Operações na conta de Alice ---");
        conta1.depositar(1000.00);
        conta1.depositar(500.00);
        conta1.sacar(200.00);
        conta1.sacar(2000.00);   // deve rejeitar — saldo insuficiente

        System.out.println("\n--- Operações na conta de Bruno ---");
        conta2.depositar(3000.00);
        conta2.sacar(750.00);

        banco.listarContas();   // mostra saldos atualizados em ordem

        // ── 3. Dois Clientes com a MESMA ContaCorrente (referência em ação) ──
        System.out.println("\n--- Agregação + passagem por referência ---");
        Cliente clienteA = new Cliente("Carlos");
        Cliente clienteB = new Cliente("Diana");

        // Ambos apontam para o MESMO objeto conta1
        clienteA.setConta(conta1);
        clienteB.setConta(conta1);   // mesma referência!

        System.out.println("\nSaldo antes do depósito via clienteA:");
        clienteA.exibirSaldo();
        clienteB.exibirSaldo();

        // Carlos deposita via sua referência
        System.out.println("\nCarlos deposita R$400,00...");
        clienteA.getConta().depositar(400.00);

        // Diana enxerga o mesmo saldo — REFERÊNCIA EM AÇÃO
        System.out.println("\nSaldo após depósito de Carlos:");
        clienteA.exibirSaldo();
        clienteB.exibirSaldo();   // mesmo valor — mesmo objeto!

        // ── 4. Cliente existe sem conta (agregação) ──
        System.out.println("\n--- Cliente sem conta (agregação) ---");
        Cliente semConta = new Cliente("Eduardo");
        semConta.exibirSaldo();  // não tem conta → não quebra o programa
    }
}