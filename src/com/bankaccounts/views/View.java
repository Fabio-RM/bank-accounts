package com.bankaccounts.views;

import com.bankaccounts.models.Account;
import com.bankaccounts.models.Transaction;
import com.bankaccounts.utils.DateUtils;

import java.util.List;

public class View {

    public void printAccountCreated(Account acc) {
        System.out.println("\nConta criada!");
        System.out.println("Número: " + acc.getAccountNumber());
        System.out.println("Saldo inicial: R$ " + acc.getBalance());
    }

    public void printAccountDeleted(Account acc) {
        System.out.println("\nConta #" + acc.getAccountNumber() + " excluída.");
    }

    public void printTransaction(Transaction tr) {
        System.out.println("Transação realizada com sucesso: ");
        System.out.println("Conta: " + tr.getAccountNumber());
        System.out.println("Tipo: " + tr.getType());
        System.out.println("Valor: R$ " + tr.getValue());
        System.out.println("Data: " + DateUtils.formatToString(tr.getTimestamp()));
        System.out.println("Descrição: " + tr.getDescription());
    }

    public void printStatement(List<Transaction> transactions) {
        System.out.println("------- Extrato -------");

        for (Transaction t : transactions) {
            System.out.printf("%s\t%s\tR$ %.2f\t%s%n",
                    DateUtils.formatToString(t.getTimestamp()),
                    t.getType(),
                    t.getValue(),
                    t.getDescription()
                    );
        }
    }

    public void printBalance(double balance) {
        System.out.printf("%nSaldo: R$ %.2f%n", balance);
    }
}
