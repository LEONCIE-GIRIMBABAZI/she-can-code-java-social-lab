package com.company.lab1.test;

import com.company.lab1.exception.DataAccessException;
import com.company.lab1.service.AccountRepository;
import org.slf4j.MDC;

import java.sql.SQLException;

public class DataAccessDemo {
    public static void main(String[] args) {
        AccountRepository accountRepository = new AccountRepository();

        MDC.put("transactionId", "TXN-1001");

        try {
            accountRepository.readAccountBalance("ACC-001");
        } catch (DataAccessException e) {
            System.out.println("Caught DataAccessException:");
            System.out.println(e.getMessage());

            if (e.getCause() instanceof SQLException) {
                System.out.println("Test passed: getCause() returns the original SQLException.");
            } else {
                System.out.println("Test failed: cause is not SQLException.");
            }

            System.out.println("Original cause:");
            System.out.println(e.getCause().getMessage());
        } finally {
            MDC.clear();
        }
    }
}