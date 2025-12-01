package com.bankaccounts.controllers;

import com.bankaccounts.exceptions.*;
import com.bankaccounts.models.Account;
import com.bankaccounts.models.Event;
import com.bankaccounts.observers.RepositoryObserver;
import com.bankaccounts.repositories.AccountRepository;
import com.bankaccounts.Factory;
import com.bankaccounts.utils.ErrorsUtils;
import com.bankaccounts.views.View;

public class AccountController implements RepositoryObserver {
    private AccountRepository accountRepository;
    private Factory factory;
    private View view;

    public AccountController(
            AccountRepository accountRepository,
            Factory factory,
            View view) {
        this.accountRepository = accountRepository;
        this.factory = factory;
        this.view = view;
    }

    public void createAccount() {
        Account acc = factory.createAccount();
        accountRepository.addAccount(acc);
    }

    public void deleteAccount(int accountNumber)
            throws AccountNotFoundException, HasFundsException {

        Account acc = accountRepository.getAccountById(accountNumber);

        double balance = acc.getBalance();
        ErrorsUtils.checkHasFunds(balance);

        accountRepository.removeAccount(acc);
    }

    public void getBalance(int accountNumber) throws AccountNotFoundException{
        Account acc = accountRepository.getAccountById(accountNumber);
        view.printBalance(accountRepository.getBalance(acc));
    }

    @Override
    public void onChange(Event e) {
        if (e.getPayload() instanceof Account) {
            Account acc = (Account) e.getPayload();

            switch (e.getType()) {
                case ACCOUNT_ADDED -> view.printAccountCreated(acc);
                case ACCOUNT_DELETED -> view.printAccountDeleted(acc);
            }
        }
    }
}