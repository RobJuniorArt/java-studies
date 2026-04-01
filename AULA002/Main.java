package AULA002;
public class Main {
    public static void main(String[] args) {
        
        // 1. Instanciar dois produtos diferentes
        Produto p1 = new Produto();
        p1.nome = "Mouse Gamer";
        p1.preco = 150.00;
        p1.quantidade = 10;

        Produto p2 = new Produto();
        p2.nome = "Teclado Mecânico";
        p2.preco = 350.00;
        p2.quantidade = 5;

        System.out.println("--- Estado Inicial ---");
        p1.exibirDados();
        p2.exibirDados();

        System.out.println("\n--- Realizando Operações ---");
        
        // 2. Realize uma entrada de estoque no primeiro
        p1.adicionarEstoque(5);

        // 3. Realize uma saída no segundo
        p2.removerEstoque(2);

        System.out.println("\n--- Estado Final ---");
        // 4. Exiba o estado final
        p1.exibirDados();
        p2.exibirDados();
    }
}