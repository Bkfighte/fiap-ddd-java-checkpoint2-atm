package br.fiap.bank.atm.model;

import java.math.BigDecimal;

public class ContaPoupanca extends Conta {

    public static final Double RENDIMENTO_MENSAL = 0.01; // 1% ao mes

    public ContaPoupanca(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial, RENDIMENTO_MENSAL);
    }

    // poupanca nao tem taxa em cima do saque
    @Override
    protected void aplicarRegraDeTaxa() {
    }

    public void aplicarTaxaMensal() {
        BigDecimal rendimento = saldo.getValor().multiply(BigDecimal.valueOf(RENDIMENTO_MENSAL));
        Dinheiro valorRendimento = new Dinheiro(rendimento);
        this.saldo = this.saldo.somar(valorRendimento);
        registrarMovimentacao(valorRendimento, TipoMovimentacao.RENDIMENTO);
    }
}
