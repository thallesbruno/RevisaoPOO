package org.example.poo.interfaces;

public class ContaPoupanca implements IContaBancaria {

    private double saldo;

    @Override
    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Depósito de R$" + valor + " realizado na Conta Poupança.");
    }

    @Override
    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado na Conta Poupança.");
        } else {
            System.out.println("Saldo insuficiente na Conta Poupança.");
        }
    }

    @Override
    public double getSaldo() {
        return saldo;
    }
}
