package br.fiap.bank.atm.application;

import br.fiap.bank.atm.model.Cliente;
import br.fiap.bank.atm.model.Conta;
import br.fiap.bank.atm.model.Dinheiro;
import br.fiap.bank.atm.model.Movimentacao;

import java.util.List;

// servico fino - so encaminha as chamadas pra Conta
public class ContaService {

    private Conta conta;

    public ContaService(Conta conta) {
        if (conta == null) {
            throw new IllegalArgumentException("Conta é obrigatória");
        }
        this.conta = conta;
    }

    public void realizarDeposito(Dinheiro valor) {
        conta.realizarDeposito(valor);
    }

    public void realizarSaque(Dinheiro valor) {
        conta.realizarSaque(valor);
    }

    public Dinheiro obterSaldo() {
        return conta.getSaldo();
    }

    public List<Movimentacao> obterMovimentacoes() {
        return conta.getMovimentacoes();
    }

    public Cliente obterCliente() {
        return conta.getCliente();
    }
}
