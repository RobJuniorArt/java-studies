package AULA003_03;

public class Aluno {
    // Atributos PRIVADOS (Regra de ouro do slide 3.5)
    private String nome;
    private double media;
    private int faltas;

    public Aluno(String nome) {
        this.nome = nome;
        this.media = 0.0;
        this.faltas = 0;
    }

    // Getters para a Main conseguir ler os dados
    public String getNome() { return nome; }
    public double getMedia() { return media; }
    public int getFaltas() { return faltas; }

    // Setters com as validações que o IntelliJ aceita (&&)
    public void setMedia(double m) {
        if (m >= 0 && m <= 10) {
            this.media = m;
        }
    }

    public void setFaltas(int f) {
        if (f >= 0) {
            this.faltas = f;
        }
    }

    public double calculaMedia(double m1, double m2, double m3) {
        double mediaTotal = (m1 + m2 + m3) / 3;
        this.media = mediaTotal;

        if (mediaTotal >= 6) {
            System.out.printf("Aprovado! ");
        } else if (mediaTotal >= 4 && mediaTotal < 6) {
            System.out.printf("Recuperação! ");
        } else {
            System.out.printf("Reprovado! ");
        }
        return mediaTotal;
    }
}