package com.bankaccounts.utils;

import com.bankaccounts.exceptions.HasFundsException;
import com.bankaccounts.exceptions.InsufficientFundsException;
import com.bankaccounts.exceptions.InvalidValueException;
import com.bankaccounts.exceptions.RetroactiveDateException;

public class ErrorsUtils {
    public static void checkInsufficientFunds(double balance, double amount) throws InsufficientFundsException {
        if (balance - amount < 0)
            throw new InsufficientFundsException(balance);
    }

    public static void checkHasFunds(double balance) throws HasFundsException {
        if (balance > 0)
            throw new HasFundsException(balance);
    }

    public static void checkRetroactiveDate(String date) throws RetroactiveDateException {
        if(DateUtils.isRetroactive(date)) {
            throw new RetroactiveDateException();
        }
    }

    public static void checkPositiveValue(double value) throws InvalidValueException {
        if (value < 0)
            throw new InvalidValueException();
    }
}
