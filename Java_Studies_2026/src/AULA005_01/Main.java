package AULA005_001;
public class Main {
    public static void main(String[] args) {

        // ── Ponto 2: teste equals/hashCode ──
        System.out.println("=== Teste equals/hashCode ===");
        Produto pa = new Produto("Notebook", 3500.00, 10);
        Produto pb = new Produto("Notebook", 2999.00, 5);  // mesmo nome, preço diferente
        System.out.println("pa.equals(pb): " + pa.equals(pb)); // true — compara pelo nome
        System.out.println("hashCode igual: " + (pa.hashCode() == pb.hashCode())); // true

        // ── Ponto 4: misturar Produto e ProdutoEletronico na Loja ──
        Loja loja = new Loja("TechStore");

        loja.adicionarProduto(new Produto("Mouse",    150.00, 50));
        loja.adicionarProduto(new Produto("Cadeira",  890.00,  8));
        loja.adicionarProduto(new ProdutoEletronico("Notebook", 3500.00, 10, 110, 24));
        loja.adicionarProduto(new ProdutoEletronico("Smartphone", 2200.00, 20, 110, 12));

        // TreeSet imprime em ordem crescente de preço; toString() correto para cada tipo
        loja.listar();

        // ── Ponto 5: instanceof + polimorfismo ──
        System.out.println("\n=== instanceof e cast seguro ===");
        for (Produto p : loja.getProdutos()) {
            System.out.print("Item: " + p.getNome() + " (R$" + p.getPreco() + ")");

            if (p instanceof ProdutoEletronico) {
                // cast seguro — sabemos que é ProdutoEletronico
                ProdutoEletronico pe = (ProdutoEletronico) p;
                System.out.print(" → Eletrônico | "
                        + pe.getVoltagem() + "V | garantia: "
                        + pe.getGarantiaMeses() + " meses");
            }
            System.out.println();
        }
    }
}