FIAP Bank ATM - Checkpoint 2
============================

Refatoracao do Checkpoint 1 para Orientacao a Objetos e Domain-Driven Design.

Repositorio: https://github.com/Bkfighte/fiap-ddd-java-checkpoint2-atm

Estrutura
---------

- `model` - entidades, value objects e regras de negocio
- `application` - servicos e factory
- `presentation` - interface com o usuario (terminal)
- `infrastructure` - repositorio em memoria

Como compilar
-------------

Na raiz do projeto:

```
javac -d out src/br/fiap/bank/atm/model/*.java src/br/fiap/bank/atm/application/*.java src/br/fiap/bank/atm/infrastructure/*.java src/br/fiap/bank/atm/presentation/*.java src/br/fiap/bank/atm/Main.java
```

Como executar
-------------

```
java -cp out br.fiap.bank.atm.Main
```

Senha de teste
--------------

A senha pre-cadastrada e `Senha@123`. Apos 3 tentativas erradas a conta e bloqueada.

Funcionalidades
---------------

- Autenticacao com bloqueio apos 3 tentativas
- Consultar saldo
- Realizar deposito
- Realizar saque (com pequena taxa registrada como movimentacao separada na ContaCorrente)
- Exibir historico de movimentacoes
