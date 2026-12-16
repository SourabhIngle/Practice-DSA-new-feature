package com.practice.developskill.records;

import java.util.List;

public class RecordDemo {

   final static String success = "SUCCESS";

    public static void main(String[] args) {

// Record Account
        Account a = new Account("A1", "Sourabh", 10188);
        Account b = new Account("A1", "Sourabh", 10188);

        System.out.println("THIS IS FROM RECORD ACCOUNT : ");
        System.out.println(a);
        System.out.println(a.holder());
        System.out.println(a.holder());
        System.out.println(a.equals(b));
        System.out.println(a == b);

        try {
            new Account("A2", "Ravi", 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error : " + e.getMessage());
        }

        System.out.println("I am rich : " + a.isRich());
        System.out.println("\n");


        //Record Transaction
        System.out.println("THIS IS FROM RECORD TRANSACTION : ");
        List<Transaction> transactions = List.of(
                new Transaction("TXN-101", 250.55, success),
                new Transaction("TXN-102", 55, "FAILED"),
                new Transaction("TXN-103", 89.55, success),
                new Transaction("TXN-104", 89.78, "FAILED"),
//                new Transaction("TXN-105", -5, "FAILED"),
                new Transaction("TXN-106", 897, success));

        double totalAmount = transactions.stream()
                .filter(t -> t.status().equals(success))
                .mapToDouble(Transaction::amount)
                .sum();

        System.out.println(totalAmount);


    }

}
