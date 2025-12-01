## Sistema Bancário — MVC + Observer + Factory

Trabalho da disciplina de Programação Orientada a Objetos da Fatec Campinas 
minisrtrada pelo Prof. Alexandre Mello Ferreira, com o objetivo de aplicar
três design patterns (MVC, Observer e Factory).

Este projeto implementa um sistema bancário simples em Java, estruturado com 
MVC, Observer e Factory Method, permitindo operações como criação de contas, 
depósitos, saques, pagamentos e geração de extrato.

### 1. Arquitetura do Sistema

#### MVC
- **Model:** Account, Transaction, Event
- **View:** classe View, responsável apenas por exibir resultados. Classe IO efetua operações de entrada e saída e Classe CLI, responsável pela interface do sistema. 
- **Controllers:** AccountController e TransactionController, que coordenam as operações

#### Repository Pattern

AccountRepository e TransactionRepository atuam como camadas de persistência em memória.

#### Observer Pattern

Os Repositories implementam RepositoryObservable que notificam Controllers e Views quando dados mudam.
Isso garante uma arquitetura desacoplada e reativa.

#### Factory Method

A classe Factory centraliza a criação de Account e Transaction, garantindo consistência e encapsulando regras de construção.

### 2. Como Executar e Testar

1. Compile e execute a classe App do projeto.
2. Os controllers permitem testar operações através de comandos na CLI como:
   - Criar contas (comando: abrir)
   - Depositar valores (comando: depositar)
   - Sacar valores (comando: sacar)
   - Consultar saldo (comando: saldo)
   - Gerar extrato a partir de uma certa data (comando: extrato)
   - Excluir conta (comando: fechar)
3. Toda mudança no sistema dispara eventos para a View, que imprime automaticamente o resultado.

### 3. Observações

As validações (saldo, data retroativa, valores inválidos etc.) estão isoladas em ErrorsUtils.

O sistema usa listas em memória, o foco é demonstrar a arquitetura e os padrões de projeto.