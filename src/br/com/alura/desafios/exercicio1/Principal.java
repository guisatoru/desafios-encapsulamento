package br.com.alura.desafios.exercicio1;

public class Principal {
    public static void main(String[] args) {
        ContaBancaria minhaConta = new ContaBancaria();
        minhaConta.titular = "Guilherme";
        minhaConta.setNumeroConta(557110683);
        minhaConta.setSaldo(1000.00);
        System.out.println("Titular da conta: " + minhaConta.titular);
        System.out.println("Numero da conta: " + minhaConta.getNumeroConta());
        System.out.println("Saldo da conta: " + minhaConta.getSaldo());

        minhaConta.setSaldo(2000);
        System.out.println("Novo saldo da conta: " + minhaConta.getSaldo());
    }
}
