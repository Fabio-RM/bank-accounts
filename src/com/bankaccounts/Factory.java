package com.bankaccounts;

import com.bankaccounts.models.Account;
import com.bankaccounts.models.Transaction;

import java.time.LocalDateTime;

public class Factory {
    private static int nextAccountNumber = 1000;
    private static int nextTransactionId = 1;

    public Account createAccount() {
        return new Account(nextAccountNumber++);
    }

    public Transaction createTransaction(int accountId, Transaction.Type type, double amount, String description) {
        return new Transaction(nextTransactionId++, accountId, type, amount, description);
    }

    public Transaction createTransaction(int accountId, Transaction.Type type, double amount, LocalDateTime timestamp, String description) {
        return new Transaction(nextTransactionId++, accountId, type, amount, timestamp, description);
    }
}
