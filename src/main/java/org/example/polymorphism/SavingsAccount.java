package org.example.polymorphism;

public class SavingsAccount extends BankAccount {
    private double minBalance = 100;

    public SavingsAccount(double balance) {
        super(balance);
    }

    public void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance -= amount;
            System.out.println("SavingsAccount: Withdrew " + amount + ", Remaining balance: " + balance);
        } else {
            System.out.println("SavingsAccount: Cannot withdraw " + amount + " (minimum balance required: " + minBalance + ")");
        }
    }
}

