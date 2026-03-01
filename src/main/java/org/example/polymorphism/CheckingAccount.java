package org.example.polymorphism;

public class CheckingAccount extends BankAccount{
    private double fee = 2.0;

    public CheckingAccount(double balance) {
        super(balance);
    }

    public void withdraw(double amount) {
        double totalAmount = amount + fee;
        if (totalAmount <= balance) {
            balance -= totalAmount;
            System.out.println("CheckingAccount: Withdrew " + amount + " + fee " + fee + ", Remaining balance: " + balance);
        } else {
            System.out.println("CheckingAccount: Insufficient funds for withdrawal + fee");
}
    }}