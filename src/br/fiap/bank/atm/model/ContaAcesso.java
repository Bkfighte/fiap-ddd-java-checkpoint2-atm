package br.fiap.bank.atm.model;

import java.util.Objects;

// value object que guarda a senha da conta e controla as tentativas
public class ContaAcesso {

    public static final Integer MAXIMO_TENTATIVAS = 3;

    private String senha;
    private Integer tentativas;
    private Boolean bloqueado;

    public ContaAcesso(String senha) {
        if (senha == null || senha.isEmpty()) {
            throw new IllegalArgumentException("Senha é obrigatória");
        }
        this.senha = senha;
        this.tentativas = 0;
        this.bloqueado = false;
    }

    public Boolean validarSenha(String senhaInformada) {
        if (bloqueado) {
            return false;
        }
        if (this.senha.equals(senhaInformada)) {
            this.tentativas = 0;
            return true;
        }
        this.tentativas = this.tentativas + 1;
        if (this.tentativas >= MAXIMO_TENTATIVAS) {
            this.bloqueado = true;
        }
        return false;
    }

    public Boolean isBloqueado() {
        return bloqueado;
    }

    public void resetarTentativas() {
        this.tentativas = 0;
        this.bloqueado = false;
    }

    public Integer getTentativasRestantes() {
        return MAXIMO_TENTATIVAS - tentativas;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof ContaAcesso)) {
            return false;
        }
        ContaAcesso outro = (ContaAcesso) obj;
        return Objects.equals(this.senha, outro.senha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(senha);
    }
}
