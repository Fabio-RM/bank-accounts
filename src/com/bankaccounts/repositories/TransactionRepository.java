package com.bankaccounts.repositories;

import com.bankaccounts.exceptions.AccountNotFoundException;
import com.bankaccounts.models.Account;
import com.bankaccounts.models.Event;
import com.bankaccounts.models.Transaction;
import com.bankaccounts.observers.RepositoryObservable;
import com.bankaccounts.observers.RepositoryObserver;
import com.bankaccounts.utils.DateUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionRepository implements RepositoryObservable {
    private AccountRepository accountRepository;
    private List<Transaction> transactions = new ArrayList<>();
    private List<RepositoryObserver> observers = new ArrayList<>();

    public TransactionRepository(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void addTransaction(Transaction t) throws AccountNotFoundException {
        Account acc = accountRepository.getAccountById(t.getAccountNumber());

        if (acc == null)
            throw new AccountNotFoundException();

        transactions.add(t);

        notifyObservers(new Event(Event.Type.TRANSACTION_ADDED, t));
    }

    public List<Transaction> getTransactionsByAccount(int accountNumber, LocalDateTime timestamp) throws AccountNotFoundException {
        List<Transaction> transactionsByAccount = new ArrayList<>();
        boolean accountFound = false;
        LocalDate date = DateUtils.getDate(timestamp);

        for (Transaction t : transactions) {
            if (t.getAccountNumber() == accountNumber) {
                accountFound = true;

                if (DateUtils.getDate(t.getTimestamp()).isAfter(date) ||
                    DateUtils.getDate(t.getTimestamp()).isEqual(date)
                ) {
                    transactionsByAccount.add(t);
                }
            }
        }

        if (!accountFound)
            throw new AccountNotFoundException();

        return transactionsByAccount;
    }

    @Override
    public void addObserver(RepositoryObserver o) { observers.add(o); }

    @Override
    public void removeObserver(RepositoryObserver o) { observers.remove(o); }

    @Override
    public void notifyObservers(Event e) {
        for (RepositoryObserver o : observers) {
            o.onChange(e);
        }
    }
}
