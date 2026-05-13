package br.fiap.bank.atm.model;

import java.math.BigDecimal;

public class ContaCorrente extends Conta {

    public static final Double TAXA_MANUTENCAO = 25.00;
    // pequena taxa por operacao de saque (esse e o "pulo do gato" - vai pro historico como TAXA)
    private static final Double TAXA_POR_SAQUE = 0.50;

    public ContaCorrente(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial, TAXA_MANUTENCAO);
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        Dinheiro taxaSaque = new Dinheiro(BigDecimal.valueOf(TAXA_POR_SAQUE));
        // se o saldo nao da nem pra taxa, nao cobra (evita negativar o saldo)
        if (saldo.menorQue(taxaSaque)) {
            return;
        }
        this.saldo = this.saldo.subtrair(taxaSaque);
        registrarMovimentacao(taxaSaque, TipoMovimentacao.TAXA);
    }

    public void aplicarTaxaMensal() {
        Dinheiro taxa = new Dinheiro(BigDecimal.valueOf(TAXA_MANUTENCAO));
        this.saldo = this.saldo.subtrair(taxa);
        registrarMovimentacao(taxa, TipoMovimentacao.TAXA);
    }
}
