package com.company.lab1.service;

import com.company.lab1.model.ParseError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TransactionCsvProcessor {
    private static final Logger logger = LoggerFactory.getLogger(TransactionCsvProcessor.class);

    public List<ParseError> processTransactions(Path inputFile, Path failureFile) {
        List<ParseError> errors = new ArrayList<>();
        int processed = 0;

        try (BufferedReader reader = Files.newBufferedReader(inputFile)) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (lineNumber == 1 && line.startsWith("transactionId")) {
                    continue;
                }

                String[] parts = line.split(",");

                if (parts.length != 4) {
                    errors.add(new ParseError(lineNumber, line, "Expected 4 columns"));
                    continue;
                }

                String transactionId = parts[0].trim();
                String fromAccount = parts[1].trim();
                String toAccount = parts[2].trim();
                String amountText = parts[3].trim();

                if (transactionId.isEmpty() || fromAccount.isEmpty() || toAccount.isEmpty() || amountText.isEmpty()) {
                    errors.add(new ParseError(lineNumber, line, "One or more fields are empty"));
                    continue;
                }

                try {
                    double amount = Double.parseDouble(amountText);

                    if (amount <= 0) {
                        errors.add(new ParseError(lineNumber, line, "Amount must be greater than zero"));
                        continue;
                    }

                    processed++;
                } catch (NumberFormatException e) {
                    errors.add(new ParseError(lineNumber, line, "Amount is not a valid number"));
                }
            }
        } catch (IOException e) {
            logger.error("Failed to process transaction CSV file: {}", inputFile, e);
        }

        writeFailures(failureFile, errors);

        logger.info("Processed: {}, Failed: {}", processed, errors.size());
        System.out.println("Processed: " + processed + ", Failed: " + errors.size());

        return errors;
    }

    private void writeFailures(Path failureFile, List<ParseError> errors) {
        try (BufferedWriter writer = Files.newBufferedWriter(failureFile)) {
            writer.write("lineNumber,reason,lineContent");
            writer.newLine();

            for (ParseError error : errors) {
                writer.write(error.getLineNumber() + "," + error.getReason() + "," + error.getLineContent());
                writer.newLine();
            }
        } catch (IOException e) {
            logger.error("Failed to write failure report file: {}", failureFile, e);
        }
    }
}