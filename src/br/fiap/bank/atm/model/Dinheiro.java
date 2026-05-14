package br.fiap.bank.atm.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

// value object para representar valores monetarios (sempre com 2 casas)
public class Dinheiro {

    private BigDecimal valor;

    public Dinheiro(BigDecimal valor) {
        if (valor == null) {
            throw new IllegalArgumentException("Valor é obrigatório");
        }
        this.valor = valor.setScale(2, RoundingMode.HALF_UP);
    }

    public Dinheiro somar(Dinheiro outro) {
        return new Dinheiro(this.valor.add(outro.valor));
    }

    public Dinheiro subtrair(Dinheiro outro) {
        return new Dinheiro(this.valor.subtract(outro.valor));
    }

    public Boolean maiorQue(Dinheiro outro) {
        return this.valor.compareTo(outro.valor) > 0;
    }

    public Boolean menorQue(Dinheiro outro) {
        return this.valor.compareTo(outro.valor) < 0;
    }

    public Boolean ehZeroOuNegativo() {
        return this.valor.compareTo(BigDecimal.ZERO) <= 0;
    }

    public BigDecimal getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Dinheiro)) {
            return false;
        }
        Dinheiro outro = (Dinheiro) obj;
        return this.valor.compareTo(outro.valor) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor.stripTrailingZeros());
    }

    @Override
    public String toString() {
        // formata como R$ 1.234,56 (estilo brasileiro)
        String texto = String.format(java.util.Locale.US, "%,.2f", valor);
        texto = texto.replace(",", "X").replace(".", ",").replace("X", ".");
        return "R$ " + texto;
    }
}
