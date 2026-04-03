package AULA005_001;

import java.util.SortedSet;
import java.util.TreeSet;

public class Loja {
    private String nome;
    private SortedSet<Produto> produtos;  // ordenado por preço
    private int contadorNotas;

    public Loja(String nome) {
        this.nome          = nome;
        this.produtos      = new TreeSet<>(new ComparaProduto()); // Comparator no construtor
        this.contadorNotas = 1;
    }

    public void adicionarProduto(Produto p) {
        produtos.add(p);
        System.out.println("Produto adicionado: " + p.getNome());
    }


    public void listar() {
        System.out.println("\n=== Catálogo da Loja: " + nome + " ===");
        for (Produto p : produtos) {
            System.out.println("  " + p);   // chama toString() polimórfico
        }
    }

    public SortedSet<Produto> getProdutos() { return produtos; }

    public NotaFiscal emitirNota(double total) {
        NotaFiscal nota = new NotaFiscal(contadorNotas++, total);
        System.out.println("Nota emitida: " + nota);
        return nota;
    }

}
