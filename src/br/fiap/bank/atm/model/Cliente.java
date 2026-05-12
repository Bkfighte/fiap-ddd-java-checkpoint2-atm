package br.fiap.bank.atm.model;

import java.util.Objects;

public class Cliente extends BaseEntity {

    private String nomeCompleto;

    public Cliente(String nomeCompleto) {
        super();
        if (nomeCompleto == null || nomeCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome completo é obrigatório");
        }
        this.nomeCompleto = nomeCompleto.trim();
    }

    // pega so a primeira palavra pra cumprimentar o usuario na tela
    public String obterPrimeiroNome() {
        String[] partes = nomeCompleto.split(" ");
        return partes[0];
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Cliente)) {
            return false;
        }
        Cliente outro = (Cliente) obj;
        return Objects.equals(this.nomeCompleto, outro.nomeCompleto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeCompleto);
    }
}
