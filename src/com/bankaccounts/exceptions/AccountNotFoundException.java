package com.bankaccounts.exceptions;

public class AccountNotFoundException extends Exception {
    public AccountNotFoundException() {
        super("Conta não encontrada");
    }
}
