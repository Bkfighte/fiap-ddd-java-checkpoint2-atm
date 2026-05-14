package br.fiap.bank.atm.presentation;

import br.fiap.bank.atm.application.AutorizacaoService;
import br.fiap.bank.atm.application.ContaService;
import br.fiap.bank.atm.model.Dinheiro;
import br.fiap.bank.atm.model.Movimentacao;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class TerminalBancarioController {

    private ContaService contaService;
    private AutorizacaoService autorizacaoService;
    private Scanner scanner;

    public TerminalBancarioController(ContaService contaService, AutorizacaoService autorizacaoService) {
        if (contaService == null || autorizacaoService == null) {
            throw new IllegalArgumentException("Servicos sao obrigatorios");
        }
        this.contaService = contaService;
        this.autorizacaoService = autorizacaoService;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean autenticado = false;
        // pede a senha ate acertar ou bloquear
        while (!autenticado && !autorizacaoService.estaBloqueado()) {
            System.out.print("Digite sua senha: ");
            String senha = scanner.nextLine();
            autenticado = autorizacaoService.autorizar(senha);
            if (!autenticado && !autorizacaoService.estaBloqueado()) {
                System.out.println("Senha incorreta. Tentativas restantes: " + autorizacaoService.getTentativasRestantes());
            }
        }

        if (autorizacaoService.estaBloqueado()) {
            System.out.println("ACESSO BLOQUEADO. Procure sua agência.");
            return;
        }

        System.out.println("\nOlá, " + contaService.obterCliente().obterPrimeiroNome() + "! Acesso autorizado.");
        exibirMenuPrincipal();
    }

    public void exibirMenuPrincipal() {
        int opcao = 0;
        do {
            System.out.println("\n===== FIAP BANK - MENU =====");
            System.out.println("[1] Consultar Saldo");
            System.out.println("[2] Fazer Depósito");
            System.out.println("[3] Fazer Saque");
            System.out.println("[4] Histórico de Movimentações");
            System.out.println("[5] Sair");
            System.out.print("Opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida.");
                continue;
            }

            switch (opcao) {
                case 1:
                    exibirSaldo();
                    break;
                case 2:
                    realizarDeposito();
                    break;
                case 3:
                    realizarSaque();
                    break;
                case 4:
                    exibirMovimentacoes();
                    break;
                case 5:
                    System.out.println("O FIAP Bank agradece sua preferência!");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 5);
    }

    public void exibirSaldo() {
        System.out.println("Saldo atual: " + contaService.obterSaldo());
    }

    public void realizarDeposito() {
        System.out.print("Valor do depósito: R$ ");
        try {
            String entrada = scanner.nextLine().replace(",", ".");
            BigDecimal valor = new BigDecimal(entrada);
            Dinheiro dinheiro = new Dinheiro(valor);
            contaService.realizarDeposito(dinheiro);
            System.out.println("Depósito realizado com sucesso. Saldo: " + contaService.obterSaldo());
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public void realizarSaque() {
        System.out.print("Valor do saque: R$ ");
        try {
            String entrada = scanner.nextLine().replace(",", ".");
            BigDecimal valor = new BigDecimal(entrada);
            Dinheiro dinheiro = new Dinheiro(valor);
            contaService.realizarSaque(dinheiro);
            System.out.println("Saque realizado com sucesso. Saldo: " + contaService.obterSaldo());
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public void exibirMovimentacoes() {
        List<Movimentacao> movs = contaService.obterMovimentacoes();
        if (movs.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
            return;
        }
        System.out.println("\n--- Histórico de Movimentações ---");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        for (int i = 0; i < movs.size(); i++) {
            Movimentacao m = movs.get(i);
            System.out.println(
                    m.getDataHora().format(formatter) + " | " + m.getTipo() + " | " + m.getValor()
            );
        }
    }
}
