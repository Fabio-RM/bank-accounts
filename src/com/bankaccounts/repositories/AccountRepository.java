package com.bankaccounts.repositories;

import com.bankaccounts.exceptions.AccountNotFoundException;
import com.bankaccounts.models.Account;
import com.bankaccounts.models.Event;
import com.bankaccounts.observers.RepositoryObservable;
import com.bankaccounts.observers.RepositoryObserver;

import java.util.ArrayList;
import java.util.List;

public class AccountRepository implements RepositoryObservable {
    private List<Account> accounts = new ArrayList<>();
    private List<RepositoryObserver> observers = new ArrayList<>();

    public void addAccount(Account a) {
        accounts.add(a);

        notifyObservers(new Event(Event.Type.ACCOUNT_ADDED, a));
    }

    public void removeAccount(Account a) {
        accounts.remove(a);

        notifyObservers(new Event(Event.Type.ACCOUNT_DELETED, a));
    }

    public Account getAccountById(int accountNumber) throws AccountNotFoundException {
        for (Account a : accounts) {
            if (a.getAccountNumber() == accountNumber) {
                return a;
            }
        }
        throw new AccountNotFoundException();
    }

    public double getBalance(Account a) {
        return a.getBalance();
    }

    @Override
    public void addObserver(RepositoryObserver o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(RepositoryObserver o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(Event e) {
        for (RepositoryObserver o : observers) {
            o.onChange(e);
        }
    }
}
