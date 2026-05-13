package br.fiap.bank.atm.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// classe base de Conta - define o template method de saque/deposito
public abstract class Conta extends BaseEntity {

    protected Cliente cliente;
    protected Dinheiro saldo;
    protected Double taxa;
    protected StatusConta status;
    protected LocalDate dataAbertura;
    protected ContaAcesso contaAcesso;
    protected List<Movimentacao> movimentacoes;

    protected Conta(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial, Double taxa) {
        super();
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente é obrigatório");
        }
        if (contaAcesso == null) {
            throw new IllegalArgumentException("Acesso é obrigatório");
        }
        if (saldoInicial == null) {
            throw new IllegalArgumentException("Saldo inicial é obrigatório");
        }
        if (taxa == null) {
            throw new IllegalArgumentException("Taxa é obrigatória");
        }
        this.cliente = cliente;
        this.contaAcesso = contaAcesso;
        this.saldo = saldoInicial;
        this.taxa = taxa;
        this.status = StatusConta.ATIVA;
        this.dataAbertura = LocalDate.now();
        this.movimentacoes = new ArrayList<Movimentacao>();
    }

    // template method - saque com a regra fixa + um gancho pra subclasse
    public final void realizarSaque(Dinheiro valor) {
        if (valor == null || valor.ehZeroOuNegativo()) {
            throw new IllegalArgumentException("Valor do saque deve ser maior que zero");
        }
        if (valor.maiorQue(saldo)) {
            throw new IllegalStateException("Saldo insuficiente");
        }
        sacar(valor);
        aplicarRegraDeTaxa();
    }

    public final void realizarDeposito(Dinheiro valor) {
        if (valor == null || valor.ehZeroOuNegativo()) {
            throw new IllegalArgumentException("Valor do depósito deve ser maior que zero");
        }
        depositar(valor);
    }

    // cada subclasse define sua propria taxa (ou ausencia dela)
    protected abstract void aplicarRegraDeTaxa();

    private void depositar(Dinheiro valor) {
        this.saldo = this.saldo.somar(valor);
        registrarMovimentacao(valor, TipoMovimentacao.DEPOSITO);
    }

    private void sacar(Dinheiro valor) {
        this.saldo = this.saldo.subtrair(valor);
        registrarMovimentacao(valor, TipoMovimentacao.SAQUE);
    }

    protected void registrarMovimentacao(Dinheiro valor, TipoMovimentacao tipo) {
        this.movimentacoes.add(new Movimentacao(valor, tipo));
    }

    public Dinheiro getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public StatusConta getStatus() {
        return status;
    }

    public ContaAcesso getContaAcesso() {
        return contaAcesso;
    }

    // copia defensiva pra ninguem alterar o historico por fora
    public List<Movimentacao> getMovimentacoes() {
        return new ArrayList<Movimentacao>(movimentacoes);
    }
}
