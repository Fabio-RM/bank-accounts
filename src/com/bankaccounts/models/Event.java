package com.bankaccounts.models;

public class Event {

    public enum Type {
        ACCOUNT_ADDED,
        ACCOUNT_DELETED,
        TRANSACTION_ADDED,
    }

    private Type type;
    private Object payload;

    public Event(Type type, Object payload) {
        this.type = type;
        this.payload = payload;
    }

    public Type getType() {
        return type;
    }

    public Object getPayload() {
        return payload;
    }
}
