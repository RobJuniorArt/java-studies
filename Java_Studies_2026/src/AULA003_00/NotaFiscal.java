package AULA003_00;

public class NotaFiscal {
    private int numero;
    private double valorTotal;

    // Construtor com acesso de pacote (package-private) — composição protegida
    // Só a Loja (mesmo pacote) pode criar NotaFiscal
    NotaFiscal(int numero, double valorTotal) {
        this.numero = numero;
        this.valorTotal = valorTotal;
    }

    public int getNumero() { return numero; }
    public double getValorTotal() { return valorTotal; }

    @Override
    public String toString() {
        return "NotaFiscal{numero=" + numero + ", valorTotal=R$" + String.format("%.2f", valorTotal) + "}";
    }
}
 