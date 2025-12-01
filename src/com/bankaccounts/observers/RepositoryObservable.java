package com.bankaccounts.observers;

import com.bankaccounts.models.Event;

public interface RepositoryObservable {
    public void addObserver(RepositoryObserver o);
    public void removeObserver(RepositoryObserver o);
    public void notifyObservers(Event e);
}
