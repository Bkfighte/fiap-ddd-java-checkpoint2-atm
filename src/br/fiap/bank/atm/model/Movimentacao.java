package br.fiap.bank.atm.model;

import java.time.LocalDateTime;
import java.util.Objects;

// cada operacao realizada na conta vira uma Movimentacao no historico
public class Movimentacao extends BaseEntity {

    private LocalDateTime dataHora;
    private Dinheiro valor;
    private TipoMovimentacao tipo;

    public Movimentacao(Dinheiro valor, TipoMovimentacao tipo) {
        super();
        if (valor == null) {
            throw new IllegalArgumentException("Valor é obrigatório");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo é obrigatório");
        }
        this.dataHora = LocalDateTime.now();
        this.valor = valor;
        this.tipo = tipo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public Dinheiro getValor() {
        return valor;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Movimentacao)) {
            return false;
        }
        Movimentacao outra = (Movimentacao) obj;
        return Objects.equals(this.dataHora, outra.dataHora)
                && Objects.equals(this.valor, outra.valor)
                && this.tipo == outra.tipo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataHora, valor, tipo);
    }
}
