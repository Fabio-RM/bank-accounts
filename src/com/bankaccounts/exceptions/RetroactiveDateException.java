package com.bankaccounts.exceptions;

public class RetroactiveDateException extends Exception {
    public RetroactiveDateException() {
        super("Não é permitido transações retroativas");
    }
}
