package com.bankaccounts.observers;

import com.bankaccounts.models.Event;

public interface RepositoryObserver {
    public void onChange(Event e);
}
