package br.fiap.bank.atm.infrastructure;

import br.fiap.bank.atm.model.Cliente;
import br.fiap.bank.atm.model.Conta;

import java.util.ArrayList;
import java.util.List;

// repositorio em memoria - guarda as contas no ArrayList
public class RepositorioContas {

    private static RepositorioContas instance;
    private List<Conta> contas;

    private RepositorioContas() {
        this.contas = new ArrayList<Conta>();
    }

    public static RepositorioContas getInstance() {
        if (instance == null) {
            instance = new RepositorioContas();
        }
        return instance;
    }

    public void salvar(Conta conta) {
        if (conta == null) {
            return;
        }
        if (!contas.contains(conta)) {
            contas.add(conta);
        }
    }

    public Conta buscarPorCliente(Cliente cliente) {
        if (cliente == null) {
            return null;
        }
        for (int i = 0; i < contas.size(); i++) {
            Conta atual = contas.get(i);
            if (atual.getCliente().equals(cliente)) {
                return atual;
            }
        }
        return null;
    }

    public List<Conta> listarTodas() {
        return new ArrayList<Conta>(contas);
    }
}
