package AULA003_04;

public class Main {
    static void main (String[] args){

        ContaBancaria conta1 = new ContaBancaria(100, "João da Silva");
        double saldoTotal1 = conta1.getSaldo();

        conta1.sacar(10);
        System.out.println("Saldo atual: " + saldoTotal1);

        conta1.sacar(45);
        saldoTotal1 = conta1.getSaldo();
        System.out.println("Saldo atual: " + saldoTotal1);
    }
}
