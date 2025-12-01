package com.bankaccounts.exceptions;

public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(double saldo) {
        super("Saldo insuficiente\tSaldo disponível: R$ " + saldo);
    }
}
