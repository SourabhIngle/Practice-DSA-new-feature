package com.practice.developskill.records;

public class RecordDemo {
    record Account(String id, String holder, double balance) {
        //compact constructor: run when an object is created
        Account {
            if (balance < 0) {
                throw new IllegalArgumentException("Balance cannot be nagative");
            }
        }

        boolean isRich() {
            return balance > 10000;
        }

        public static void main(String[] args) {
            Account a = new Account("A1", "Sourabh", 10188);
            Account b = new Account("A1", "Sourabh", 10188);

            System.out.println(a);
            System.out.println(a.holder);
            System.out.println(a.holder());
            System.out.println(a.equals(b));
            System.out.println(a == b);

            try {
                new Account("A2", "Ravi", 10);
            } catch (IllegalArgumentException e) {
                System.out.println("Error : " + e.getMessage());
            }

            System.out.println("I am rich : " + a.isRich());
        }
    }
}
