package AULA001;

public class Aluno {
    // Atributos (o que o aluno TEM)
    public String nome;
    public int idade;
    public double[] notas = new double[3];

    // Método (o que o aluno FAZ ou CALCULA)
    public double calcularMedia() {
        return (notas[0] + notas[1] + notas[2]) / 3;
    }

    public String verificarStatus() {
        if (calcularMedia() >= 6) {
            return "Parabéns, aprovado!";
        } else {
            return "Estude mais";
        }
    }
}   