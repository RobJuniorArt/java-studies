package AULA005_001;
public class ProdutoEletronico extends Produto{

    private int voltagem;       // ex: 110 ou 220
    private int garantiaMeses;  // ex: 12, 24

    public ProdutoEletronico(String nome, double preco, int quantidade,
                             int voltagem, int garantiaMeses) {
        super(nome, preco, quantidade);   // chama construtor de Produto
        this.voltagem      = voltagem;
        this.garantiaMeses = garantiaMeses;
    }

    public int getVoltagem()      { return voltagem; }
    public int getGarantiaMeses() { return garantiaMeses; }

    // ── Ponto 1: toString chama super.toString() e acrescenta novos campos ──
    @Override
    public String toString() {
        return super.toString()
                + " | voltagem=" + voltagem + "V"
                + ", garantia=" + garantiaMeses + " meses";
    }
}
