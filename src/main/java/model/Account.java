package com.company.lab1.model;

public class Account {
    private String accountNumber;
    private String ownerName;
    private double balance;
    private boolean flaggedForFraud;

    public Account(String accountNumber, String ownerName, double balance, boolean flaggedForFraud) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
        this.flaggedForFraud = flaggedForFraud;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isFlaggedForFraud() {
        return flaggedForFraud;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", balance=" + balance +
                ", flaggedForFraud=" + flaggedForFraud +
                '}';
    }
}