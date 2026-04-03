package AULA005_001;
public class NotaFiscal {
    private int numero;
    private double valorTotal;

    NotaFiscal(int numero, double valorTotal) {   // package-private: composição protegida
        this.numero     = numero;
        this.valorTotal = valorTotal;
    }

    public int    getNumero()     { return numero; }
    public double getValorTotal() { return valorTotal; }

    @Override
    public String toString() {
        return "NotaFiscal{numero=" + numero
                + ", valorTotal=R$" + String.format("%.2f", valorTotal) + "}";
    }
}
