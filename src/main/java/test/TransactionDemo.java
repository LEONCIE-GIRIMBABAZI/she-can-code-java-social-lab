package com.company.lab1.test;

import com.company.lab1.exception.FraudDetectedException;
import com.company.lab1.exception.InsufficientFundsException;
import com.company.lab1.exception.TransactionException;
import com.company.lab1.model.Account;
import com.company.lab1.service.TransactionService;

public class TransactionDemo {
    public static void main(String[] args) {
        TransactionService transactionService = new TransactionService();

        Account source = new Account("ACC-001", "Alice", 500.00, false);
        Account destination = new Account("ACC-002", "Bob", 100.00, false);
        Account fraudAccount = new Account("ACC-003", "Eve", 1000.00, true);

        System.out.println("Before successful transfer:");
        System.out.println(source);
        System.out.println(destination);

        try {
            transactionService.transfer(source, destination, 200.00);
            System.out.println("Transfer completed successfully.");
        } catch (InsufficientFundsException e) {
            System.out.println("Insufficient funds error: " + e.getMessage());
        } catch (FraudDetectedException e) {
            System.out.println("Fraud error: " + e.getMessage());
        } catch (TransactionException e) {
            System.out.println("Transaction error: " + e.getMessage());
        }

        System.out.println("After successful transfer:");
        System.out.println(source);
        System.out.println(destination);

        System.out.println();

        try {
            transactionService.transfer(source, destination, 10000.00);
        } catch (InsufficientFundsException e) {
            System.out.println("Expected insufficient funds error: " + e.getMessage());
        } catch (FraudDetectedException e) {
            System.out.println("Fraud error: " + e.getMessage());
        } catch (TransactionException e) {
            System.out.println("Transaction error: " + e.getMessage());
        }

        System.out.println();

        try {
            transactionService.transfer(fraudAccount, destination, 50.00);
        } catch (InsufficientFundsException e) {
            System.out.println("Insufficient funds error: " + e.getMessage());
        } catch (FraudDetectedException e) {
            System.out.println("Expected fraud error: " + e.getMessage());
        } catch (TransactionException e) {
            System.out.println("Transaction error: " + e.getMessage());
        }
    }
}