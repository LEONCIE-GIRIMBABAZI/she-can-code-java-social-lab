package com.company.lab1.test;

import com.company.lab1.model.ParseError;
import com.company.lab1.service.TransactionCsvProcessor;

import java.nio.file.Path;
import java.util.List;

public class CsvProcessorDemo {
    public static void main(String[] args) {
        TransactionCsvProcessor processor = new TransactionCsvProcessor();

        Path inputFile = Path.of("src/main/resources/transactions.csv");
        Path failureFile = Path.of("src/main/resources/failed-transactions.csv");

        List<ParseError> errors = processor.processTransactions(inputFile, failureFile);

        System.out.println("Failure details:");
        for (ParseError error : errors) {
            System.out.println(error);
        }

        System.out.println("Failure report written to:");
        System.out.println(failureFile.toAbsolutePath());
    }
}