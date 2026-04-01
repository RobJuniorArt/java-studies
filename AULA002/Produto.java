package AULA002;
public class Produto {
    // Atributos
    public String nome;
    public double preco;
    public int quantidade;

    // Método para mostrar os dados
    public void exibirDados() {
        System.out.printf("Produto: %s | Preço: R$ %.2f | Estoque: %d%n", nome, preco, quantidade);
    }

    // Método para somar ao estoque
    public void adicionarEstoque(int qtd) {
        this.quantidade += qtd;
        System.out.println(qtd + " unidades adicionadas ao estoque de " + nome);
    }

    // Método para subtrair (com validação)
    public void removerEstoque(int qtd) {
        if (qtd <= this.quantidade) {
            this.quantidade -= qtd;
            System.out.println(qtd + " unidades removidas do estoque de " + nome);
        } else {
            System.out.println("Erro: Estoque insuficiente para remover " + qtd + " unidades.");
        }
    }
}