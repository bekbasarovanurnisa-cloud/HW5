package org.example.constructor;

public class Account {
    String accountNumber;
    double balance;

    public Account(String accountNumber, double balance) {

        if (accountNumber == null || accountNumber.isEmpty()) {
            System.out.println("Error: Account number cannot be null or empty!");
            this.accountNumber = null;
        } else {
            this.accountNumber = accountNumber;
        }

        if (balance < 0) {
            System.out.println("Error: Balance cannot be negative!");
            this.balance = 0;
        } else {
            this.balance = balance;
        }
    }

    public void info() {
        System.out.println("Account: " + accountNumber + ", Balance: " + balance);
    }
}