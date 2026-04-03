package AULA003_00;

import java.util.ArrayList;
import java.util.List;

public class Loja {

    private String nome;
    private List<Produto> produtos;
    private int contadorNotas;

    public Loja(String nome) {
        this.nome = nome;
        this.produtos = new ArrayList<>();  // construtor inicializa a lista
        this.contadorNotas = 1;
    }

    // Agregação: Produto existe independente da Loja
    public void adicionarProduto(Produto p) {
        produtos.add(p);
        System.out.println("Produto adicionado: " + p.getNome());
    }

    public List<Produto> getProdutos() { return produtos; }

    // Composição: NotaFiscal é criada DENTRO da Loja
    public NotaFiscal emitirNota(double total) {
        NotaFiscal nota = new NotaFiscal(contadorNotas++, total);
        System.out.println("Nota emitida pela loja: " + nota);
        return nota;
    }

    @Override
    public String toString() {
        return "Loja{nome='" + nome + "', produtos=" + produtos.size() + "}";
    }

}
 