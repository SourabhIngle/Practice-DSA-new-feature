package com.practice.developskill.records;

public record Account(String id, String holder, double balance) {
    //compact constructor: run when an object is created
    public Account {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be nagative");
        }
    }

    boolean isRich() {
        return balance > 10000;
    }
}
