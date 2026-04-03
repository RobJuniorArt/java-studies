package AULA003_02;

public class ContaCorrente {
    private String titular;
    private double saldo;
    private int numeroConta;

    public ContaCorrente(String titular, double saldo, int numeroConta) {
        this.titular     = titular;
        this.saldo       = saldo;
        this.numeroConta = numeroConta;
    }

    public String getTitular()    { return titular; }
    public double getSaldo()      { return saldo; }
    public int getNumeroConta()   { return numeroConta; }

    // depositar: qualquer valor positivo é aceito
    public void depositar(double v) {
        if (v <= 0) {
            System.out.println("Valor de depósito inválido.");
            return;
        }
        saldo += v;
        System.out.println("Depósito de R$" + v + " realizado. Saldo atual: R$" + saldo);
    }

    // sacar: valida se há saldo suficiente
    public void sacar(double v) {
        if (v <= 0) {
            System.out.println("Valor de saque inválido.");
            return;
        }
        if (v > saldo) {
            System.out.println("Saldo insuficiente. Saldo atual: R$" + saldo);
            return;
        }
        saldo -= v;
        System.out.println("Saque de R$" + v + " realizado. Saldo atual: R$" + saldo);
    }

    @Override
    public String toString() {
        return "ContaCorrente{numero=" + numeroConta
                + ", titular='" + titular + "'"
                + ", saldo=R$" + String.format("%.2f", saldo) + "}";
    }

}
