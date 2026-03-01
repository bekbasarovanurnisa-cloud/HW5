package org.example.inheritance;

public class SavingsAccount extends BankAccount {
    public SavingsAccount(double balance) {
        super(balance);
    }
        public void withdraw ( double amount){


            if (balance - amount < 100) {
                System.out.println("Cannot withdraw. Balance must not fall below 100.");
            } else {
                balance -= amount;
                System.out.println("Withdrawn: " + amount);
            }
        }
    }

