package com.bankaccounts;

import com.bankaccounts.controllers.AccountController;
import com.bankaccounts.controllers.TransactionController;
import com.bankaccounts.repositories.AccountRepository;
import com.bankaccounts.repositories.TransactionRepository;
import com.bankaccounts.views.CLI;
import com.bankaccounts.views.View;

public class App {
    public static void main(String[] args) {
        View view = new View();
        Factory factory = new Factory();
        AccountRepository accountRepository = new AccountRepository();
        TransactionRepository transactionRepository = new TransactionRepository(accountRepository);

        AccountController accountController = new AccountController(accountRepository, factory, view);
        TransactionController transactionController = new TransactionController(accountRepository, transactionRepository, factory, view);

        accountRepository.addObserver(accountController);
        transactionRepository.addObserver(transactionController);

        CLI cli = new CLI(accountController, transactionController, view);

        cli.run();
    }
}