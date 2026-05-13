package br.fiap.bank.atm.application;

import br.fiap.bank.atm.model.Conta;

public class AutorizacaoService {

    private Conta conta;

    public AutorizacaoService(Conta conta) {
        if (conta == null) {
            throw new IllegalArgumentException("Conta é obrigatória");
        }
        this.conta = conta;
    }

    public Boolean autorizar(String senha) {
        return conta.getContaAcesso().validarSenha(senha);
    }

    public Boolean estaBloqueado() {
        return conta.getContaAcesso().isBloqueado();
    }

    public Integer getTentativasRestantes() {
        return conta.getContaAcesso().getTentativasRestantes();
    }
}
