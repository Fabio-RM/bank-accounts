package com.bankaccounts.models;

import java.time.LocalDateTime;

public class Transaction {

    public enum Type {
        WITHDRAW,
        DEPOSIT,
        PAYMENT
    };

    private int id;
    private int accountNumber;
    private Type type;
    private double value;
    private LocalDateTime timestamp;
    private String description;

    public Transaction(int id, int accountNumber, Type type, double value, String description) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.type = type;
        this.value = value;
        this.description = description;
        this.timestamp = LocalDateTime.now();
    }

    public Transaction(int id, int accountNumber, Type type, double value, LocalDateTime timestamp, String description) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.type = type;
        this.value = value;
        this.description = description;
        this.timestamp = timestamp;
    }

    public int getId() {
        return id;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
