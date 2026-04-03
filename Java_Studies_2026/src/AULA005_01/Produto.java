package AULA005_001;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getNome()       { return nome; }
    public double getPreco()      { return preco; }
    public int getQuantidade()    { return quantidade; }

    public void setNome(String nome)          { this.nome = nome; }
    public void setPreco(double preco)        { this.preco = preco; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    // ── Ponto 2: equals compara pelo nome ──
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;           // mesma referência
        if (!(obj instanceof Produto)) return false; // tipo errado ou null
        Produto outro = (Produto) obj;
        return this.nome.equals(outro.nome);
    }

    // ── Ponto 2: hashCode consistente com equals ──
    @Override
    public int hashCode() {
        return nome.hashCode();
    }

    @Override
    public String toString() {
        return "Produto{nome='" + nome + "', preco=" + preco + ", quantidade=" + quantidade + "}";
    }

}
