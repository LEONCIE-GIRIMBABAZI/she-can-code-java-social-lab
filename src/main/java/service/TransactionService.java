package com.company.lab1.service;

import com.company.lab1.exception.FraudDetectedException;
import com.company.lab1.exception.InsufficientFundsException;
import com.company.lab1.exception.TransactionException;
import com.company.lab1.model.Account;

public class TransactionService {
    public void transfer(Account from, Account to, double amount) throws TransactionException {
        if (from.isFlaggedForFraud() || to.isFlaggedForFraud()) {
            throw new FraudDetectedException(
                    "TXN-FRAUD-001",
                    "Transaction blocked because one account is flagged for fraud."
            );
        }

        if (amount <= 0) {
            throw new TransactionException(
                    "TXN-INVALID-001",
                    "Transfer amount must be greater than zero."
            );
        }

        if (from.getBalance() < amount) {
            throw new InsufficientFundsException(
                    "TXN-FUNDS-001",
                    "Insufficient funds. Available balance: " + from.getBalance() + ", requested: " + amount
            );
        }

        from.withdraw(amount);
        to.deposit(amount);
    }
}