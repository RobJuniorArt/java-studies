package AULA003_00;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // ── Ponto 3: instanciar Produtos com construtor da Aula 3 ──
        Produto p1 = new Produto("Notebook", 3500.00, 10);
        Produto p2 = new Produto("Mouse", 150.00, 50);

        Loja loja = new Loja("TechStore");
        loja.adicionarProduto(p1);
        loja.adicionarProduto(p2);

        // Verificar que Produtos existem independente da Loja (agregação)
        System.out.println("\n--- Produtos existem fora da Loja ---");
        System.out.println(p1);
        System.out.println(p2);

        // ── Ponto 4: demonstrar referência ──
        System.out.println("\n--- Demonstração de Referência ---");
        Produto ref1 = new Produto("Teclado", 200.00, 30);
        Produto ref2 = new Produto("Monitor", 1200.00, 5);

        System.out.println("Antes: ref1 = " + ref1.getNome() + " | ref2 = " + ref2.getNome());

        ref1 = ref2; // ref1 agora aponta para o mesmo objeto que ref2

        System.out.println("Depois (ref1 = ref2):");
        System.out.println("ref1.getNome() = " + ref1.getNome()); // Monitor
        System.out.println("ref2.getNome() = " + ref2.getNome()); // Monitor — mesmo valor!

        // ── Ponto 5: emitir NotaFiscal pela Loja ──
        System.out.println("\n--- Emissão de Nota Fiscal ---");
        NotaFiscal nota = loja.emitirNota(3650.00);
        System.out.println("Nota recebida no main: " + nota);

        // Tentar criar NotaFiscal diretamente no main:
        // NotaFiscal notaProibida = new NotaFiscal(99, 0.0);
        // ↑ ERRO de compilação! Construtor package-private não acessível fora do pacote
        //   → demonstra composição protegida
    }
}

 