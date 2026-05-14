package br.fiap.bank.atm;

import br.fiap.bank.atm.application.AutorizacaoService;
import br.fiap.bank.atm.application.ContaFactory;
import br.fiap.bank.atm.application.ContaService;
import br.fiap.bank.atm.infrastructure.RepositorioContas;
import br.fiap.bank.atm.model.Cliente;
import br.fiap.bank.atm.model.Conta;
import br.fiap.bank.atm.model.ContaAcesso;
import br.fiap.bank.atm.model.Dinheiro;
import br.fiap.bank.atm.presentation.TerminalBancarioController;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        // monta um cliente e a senha de teste
        Cliente cliente = new Cliente("João da Silva");
        // senha pre-cadastrada pra fins de teste: Senha@123
        ContaAcesso acesso = new ContaAcesso("Senha@123");

        // usa a factory (singleton) pra criar a conta - retorno polimorfico de Conta
        ContaFactory factory = ContaFactory.getInstance();
        Conta conta = factory.criarContaCorrente(cliente, acesso, new Dinheiro(new BigDecimal("100.00")));

        // guarda no repositorio
        RepositorioContas.getInstance().salvar(conta);

        // monta os services em cima da conta
        ContaService contaService = new ContaService(conta);
        AutorizacaoService autorizacaoService = new AutorizacaoService(conta);

        System.out.println("=================================");
        System.out.println(" Bem-vindo ao FIAP Bank ATM");
        System.out.println("=================================");
        System.out.println("Cliente: " + cliente.getNomeCompleto());

        TerminalBancarioController terminal = new TerminalBancarioController(contaService, autorizacaoService);
        terminal.iniciar();
    }
}
