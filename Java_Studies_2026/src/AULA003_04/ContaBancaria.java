package AULA003_04;

public class ContaBancaria {
    private double saldo;
    private String titular;

    public ContaBancaria(double saldo, String titular){
        this.saldo = saldo;
        this.titular = titular;
    }

    public double sacar(double value){
        if(value > 0 && value <= this.saldo){
            this.saldo -= value;
        }
        return value;
    }

    public double getSaldo(){
        return this.saldo;
    }
}
