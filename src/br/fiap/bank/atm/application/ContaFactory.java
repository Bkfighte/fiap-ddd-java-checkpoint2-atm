package br.fiap.bank.atm.application;

import br.fiap.bank.atm.model.Cliente;
import br.fiap.bank.atm.model.Conta;
import br.fiap.bank.atm.model.ContaAcesso;
import br.fiap.bank.atm.model.ContaCorrente;
import br.fiap.bank.atm.model.ContaPoupanca;
import br.fiap.bank.atm.model.Dinheiro;

// Singleton + Factory - decide qual tipo concreto de Conta criar
public class ContaFactory {

    private static ContaFactory instance;

    private ContaFactory() {
    }

    public static ContaFactory getInstance() {
        if (instance == null) {
            instance = new ContaFactory();
        }
        return instance;
    }

    public Conta criarContaCorrente(Cliente cliente, ContaAcesso acesso, Dinheiro saldo) {
        return new ContaCorrente(cliente, acesso, saldo);
    }

    public Conta criarContaPoupanca(Cliente cliente, ContaAcesso acesso, Dinheiro saldo) {
        return new ContaPoupanca(cliente, acesso, saldo);
    }
}
