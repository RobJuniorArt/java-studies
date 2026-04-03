import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(java.util.Locale.US);
        
        // Criando as variáveis locais para usar aqui no main
        double[] notas = new double[3];

        System.out.println("Digite seu nome:");
        String nome = teclado.nextLine(); 
        // Não precisa de outro nextLine aqui se o próximo for número

        System.out.println("Digite sua idade:");
        int idade = teclado.nextInt(); // 'int' com 'i' minúsculo

        // Loop para as 3 notas (índices 0, 1 e 2)
        for(int i = 0; i < 3; i++){
            System.out.println("Digite a nota " + (i + 1) + ":");
            notas[i] = teclado.nextDouble(); // Atribui direto ao índice i do array
        }

        double media = (notas[0] + notas[1] + notas[2]) / 3; 
        
        
        System.out.println("\n--- Dados Cadastrados ---");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.printf("Media: %.2f%n", media);
        if(media >= 6){
            System.out.println("Parabéns, aprovado!");
        }else{
            System.out.println("Estude mais");
        }
        
        teclado.close();
    }
}