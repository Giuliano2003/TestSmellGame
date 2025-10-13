package com.dariotintore.tesi;


public class BankAccount {
    private int balance;

    public BankAccount(int openingBalance) {
        this.balance = openingBalance;
    }

    public void deposit(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount > 0");
        balance += amount;
    }

    public void withdraw(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount > 0");
        if (amount > balance) throw new IllegalArgumentException("insufficient");
        balance -= amount;
    }

    public void applyFeePercent(int percent) {
        // percent intero, es. 2 = 2%
        balance -= (balance * percent) / 100;
    }

    public int getBalance() { return balance; }
}
