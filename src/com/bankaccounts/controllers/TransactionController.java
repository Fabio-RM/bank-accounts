package com.bankaccounts.controllers;

import com.bankaccounts.Factory;
import com.bankaccounts.exceptions.AccountNotFoundException;
import com.bankaccounts.exceptions.InsufficientFundsException;
import com.bankaccounts.exceptions.InvalidValueException;
import com.bankaccounts.exceptions.RetroactiveDateException;
import com.bankaccounts.models.Account;
import com.bankaccounts.models.Event;
import com.bankaccounts.observers.RepositoryObserver;
import com.bankaccounts.repositories.AccountRepository;
import com.bankaccounts.models.Transaction;
import com.bankaccounts.repositories.TransactionRepository;
import com.bankaccounts.utils.DateUtils;
import com.bankaccounts.utils.ErrorsUtils;
import com.bankaccounts.views.View;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class TransactionController implements RepositoryObserver {
    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;
    private Factory factory;
    private View view;

    public TransactionController(
            AccountRepository accountRepository,
            TransactionRepository transactionRepository,
            Factory factory,
            View view) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.factory = factory;
        this.view = view;
    }

    public void deposit(int accountNumber, double amount, String date, String description)
            throws RetroactiveDateException, InvalidValueException, AccountNotFoundException {

        // Formata a data
        LocalDateTime timestamp = DateUtils.formatToDateTime(date);

        ErrorsUtils.checkPositiveValue(amount);
        ErrorsUtils.checkRetroactiveDate(date);

        // Atualiza o saldo se não for data futura
        if (timestamp.toLocalDate().equals(LocalDate.now())) {
            Account acc = accountRepository.getAccountById(accountNumber);
            acc.setBalance(acc.getBalance() + amount);
        }

        Transaction tr = factory.createTransaction(accountNumber, Transaction.Type.DEPOSIT, amount, timestamp, description);
        transactionRepository.addTransaction(tr);
    }

    public void withdraw(int accountNumber, double amount, String description)
            throws AccountNotFoundException, InsufficientFundsException, InvalidValueException {

        double balance = accountRepository.getAccountById(accountNumber).getBalance();

        ErrorsUtils.checkPositiveValue(amount);
        ErrorsUtils.checkInsufficientFunds(balance, amount);

        // Atualiza o saldo
        Account acc = accountRepository.getAccountById(accountNumber);
        acc.setBalance(acc.getBalance() - amount);

        Transaction tr = factory.createTransaction(accountNumber, Transaction.Type.WITHDRAW, amount, description);
        transactionRepository.addTransaction(tr);
    }

    public void payment(int accountNumber, double amount, String date, String description)
            throws InsufficientFundsException, RetroactiveDateException, InvalidValueException, AccountNotFoundException {

        // Formata a data
        LocalDateTime timestamp = DateUtils.formatToDateTime(date);

        double currentBalance = accountRepository.getAccountById(accountNumber).getBalance();

        ErrorsUtils.checkPositiveValue(amount);
        ErrorsUtils.checkInsufficientFunds(currentBalance, amount);
        ErrorsUtils.checkRetroactiveDate(date);

        // Atualiza o saldo se não for data futura
        if (timestamp.toLocalDate().equals(LocalDate.now())) {
            Account acc = accountRepository.getAccountById(accountNumber);
            acc.setBalance(acc.getBalance() - amount);
        }

        Transaction tr = factory.createTransaction(accountNumber, Transaction.Type.PAYMENT, amount, timestamp, description);
        transactionRepository.addTransaction(tr);
    }

    public void getAccountStatement(int accountNumber, String date) throws AccountNotFoundException {
        LocalDateTime timestamp = DateUtils.formatToDateTime(date);

        List<Transaction> statement = transactionRepository.getTransactionsByAccount(accountNumber, timestamp);
        view.printStatement(statement);
    }

    @Override
    public void onChange(Event e) {
        if (e.getType() == Event.Type.TRANSACTION_ADDED && e.getPayload() instanceof Transaction) {
            Transaction tr = (Transaction) e.getPayload();
            view.printTransaction(tr);
        }
    }
}
