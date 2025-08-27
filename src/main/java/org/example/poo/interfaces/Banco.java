package org.example.poo.interfaces;

public class Banco {
    public static void main(String[] args) {
        IContaBancaria conta1 = new ContaCorrente();
        IContaBancaria conta2 = new ContaPoupanca();

        conta1.depositar(500);
        conta1.sacar(200);
        System.out.println("Saldo Conta Corrente: R$" + conta1.getSaldo());

        conta2.depositar(1000);
        conta2.sacar(1200);
        System.out.println("Saldo Conta Poupança: R$" + conta2.getSaldo());
    }
}
