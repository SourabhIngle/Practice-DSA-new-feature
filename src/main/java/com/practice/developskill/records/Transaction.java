package com.practice.developskill.records;

public record Transaction(String id, double amount, String status) {

    //compact constructor: run when an object is created
    public Transaction {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transaction amount must be greater than 0");
        }
    }

}
