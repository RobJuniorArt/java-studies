package AULA002_02;

public class Main {

    static void main(String[] args) {
        
        Livro livro1 = new Livro("Dom casmurro", "Machado de Assis", 1899, 39.90);
        Livro livro2 = new Livro("O Senhor dos Aneis", "Tolkien", 1954, 79.90);

        System.out.println(livro1.getAutor());
        System.out.println(livro2.getAnoPublicacao());

        System.out.println("Hello World");
    }

}
