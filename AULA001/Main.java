package AULA001;

import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(Locale.US);

        // INSTANCIAR: Criando um objeto 'aluno1' a partir do molde 'Aluno'
        Aluno aluno1 = new Aluno();

        System.out.println("Nome do aluno:");
        aluno1.nome = teclado.nextLine();

        System.out.println("Idade:");
        aluno1.idade = teclado.nextInt();

        for (int i = 0; i < 3; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            aluno1.notas[i] = teclado.nextDouble();
        }

        // Exibindo os resultados usando os métodos da classe Aluno
        System.out.println("\n--- Boletim ---");
        System.out.println("Aluno: " + aluno1.nome);
        System.out.printf("Média Final: %.2f%n", aluno1.calcularMedia());
        System.out.println("Status: " + aluno1.verificarStatus());

        teclado.close();
    }
}