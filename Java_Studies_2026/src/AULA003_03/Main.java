package AULA003_03;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("João");

        // Usamos os métodos para alterar os dados (Encapsulamento)
        aluno1.setMedia(4.9);
        aluno1.setFaltas(12);

        // Chama o cálculo
        aluno1.calculaMedia(5.1, 7.6, 7.3);

        // Exibe os resultados usando os Getters
        System.out.println("\n--- Dados do Aluno ---");
        System.out.println("Nome: " + aluno1.getNome());
        System.out.println("Faltas: " + aluno1.getFaltas());
        System.out.printf("Média Registada: %.2f\n", aluno1.getMedia());
    }
}