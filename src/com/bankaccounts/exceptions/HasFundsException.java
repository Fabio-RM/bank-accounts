package com.bankaccounts.exceptions;

public class HasFundsException extends Exception {
    public HasFundsException(double balance) {
        super("Não foi possível encerrar a conta.\n" +
                "Saldo disponível: R$ " + balance +
                "\nPor favor, retire todo valor antes de encerrar a conta");
    }
}
