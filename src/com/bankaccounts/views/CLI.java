package com.bankaccounts.views;

import com.bankaccounts.controllers.AccountController;
import com.bankaccounts.controllers.TransactionController;
import com.bankaccounts.exceptions.*;

public class CLI {
    private AccountController accountController;
    private TransactionController transactionController;
    private View view;

    private IO input = new IO();
    private boolean running = true;

    public CLI(AccountController accountController, TransactionController transactionController, View view) {
        this.accountController = accountController;
        this.transactionController = transactionController;
        this.view = view;
    }

    public void run() {
        while (running) {
            String command = input.getStringInput("> ");

            try {
                switch (command) {
                    case "abrir" -> accountController.createAccount();
                    case "depositar" -> handleDeposit();
                    case "sacar" -> handleWithdraw();
                    case "saldo" -> handleGetBalance();
                    case "extrato" -> handleGetStatement();
                    case "fechar" -> handleDeleteAccount();
                    case "sair" -> running = false;
                    default -> System.out.println("Comando desconhecido");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void handleGetBalance() throws AccountNotFoundException {
        int accountNumber = input.requestAccountNumber();
        accountController.getBalance(accountNumber);
    }

    private void handleDeposit()
            throws InvalidValueException, RetroactiveDateException, AccountNotFoundException {
        int accountNumber = input.requestAccountNumber();
        double amount = input.requestAmount();
        String date = input.requestDate();
        String description = input.requestDescription();
        transactionController.deposit(accountNumber, amount, date, description);
    }

    private void handleWithdraw()
            throws InvalidValueException, InsufficientFundsException, AccountNotFoundException {
        int accountNumber = input.requestAccountNumber();
        double amount = input.requestAmount();
        String description = input.requestDescription();
        transactionController.withdraw(accountNumber, amount, description);
    }

    private void handleGetStatement() throws AccountNotFoundException {
        int accountNumber = input.requestAccountNumber();
        String date = input.requestDate();
        transactionController.getAccountStatement(accountNumber, date);
    }

    private void handleDeleteAccount() throws HasFundsException, AccountNotFoundException {
        int accountNumber = input.requestAccountNumber();
        accountController.deleteAccount(accountNumber);
    }
}
