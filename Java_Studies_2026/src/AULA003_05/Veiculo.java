package AULA003_05;

public class Veiculo {

    private String marca;
    private String modelo;
    private int ano;
    private double preco;

    public Veiculo(String marca, String modelo, int ano, double preco){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.preco = preco;
    }

    public void depreciarPreco(double percentual){
        this.preco -= this.preco * (percentual / 100);
        return;
    }


}
