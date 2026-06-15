package com.company.lab1.service;

import com.company.lab1.exception.DataAccessException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import java.sql.SQLException;

public class AccountRepository {
    private static final Logger logger = LoggerFactory.getLogger(AccountRepository.class);

    public double readAccountBalance(String accountNumber) {
        try {
            return simulateDatabaseRead(accountNumber);
        } catch (SQLException e) {
            DataAccessException dataAccessException = new DataAccessException(
                    "DB-READ-001",
                    "Failed to read account balance for account: " + accountNumber,
                    e
            );

            logger.error(
                    "Transaction ID: {}, error while reading account balance",
                    MDC.get("transactionId"),
                    dataAccessException
            );

            throw dataAccessException;
        }
    }

    private double simulateDatabaseRead(String accountNumber) throws SQLException {
        throw new SQLException("Database connection failed while reading account: " + accountNumber);
    }
}