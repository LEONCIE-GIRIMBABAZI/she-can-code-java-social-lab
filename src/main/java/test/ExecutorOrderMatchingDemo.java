package com.company.lab1.test;

import com.company.lab1.concurrency.OrderBook;
import com.company.lab1.model.MatchResult;
import com.company.lab1.model.Order;
import com.company.lab1.model.OrderType;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorOrderMatchingDemo {
    private static final int RUNS = 5;
    private static final int ORDER_PAIRS_PER_RUN = 1000;

    public static void main(String[] args) {
        int threadPoolSize = Runtime.getRuntime().availableProcessors();

        System.out.println("Available processors: " + threadPoolSize);
        System.out.println("Using FixedThreadPool size: " + threadPoolSize);
        System.out.println();

        double totalThroughput = 0.0;

        for (int run = 1; run <= RUNS; run++) {
            double throughput = runBenchmark(run, threadPoolSize);
            totalThroughput += throughput;
        }

        double averageThroughput = totalThroughput / RUNS;

        System.out.println();
        System.out.println("Average throughput over " + RUNS + " runs: " + averageThroughput + " matches/second");
    }

    private static double runBenchmark(int runNumber, int threadPoolSize) {
        OrderBook orderBook = new OrderBook();
        ExecutorService executorService = Executors.newFixedThreadPool(threadPoolSize);
        List<Future<MatchResult>> futures = new ArrayList<>();

        for (int i = 0; i < ORDER_PAIRS_PER_RUN; i++) {
            Order buyOrder = new Order(
                    "BUY-R" + runNumber + "-" + i,
                    OrderType.BUY,
                    "AAPL",
                    10,
                    150.00
            );

            Order sellOrder = new Order(
                    "SELL-R" + runNumber + "-" + i,
                    OrderType.SELL,
                    "AAPL",
                    10,
                    149.50
            );

            orderBook.addOrder(buyOrder);
            orderBook.addOrder(sellOrder);
        }

        long startTime = System.nanoTime();

        for (int i = 0; i < ORDER_PAIRS_PER_RUN; i++) {
            Future<MatchResult> future = executorService.submit(() -> {
                List<MatchResult> results = orderBook.matchOrders();

                if (results.isEmpty()) {
                    return null;
                }

                return results.getFirst();
            });

            futures.add(future);
        }

        int matchedCount = 0;

        for (Future<MatchResult> future : futures) {
            try {
                MatchResult result = future.get();

                if (result != null) {
                    matchedCount++;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Run " + runNumber + ": matching was interrupted.");
            } catch (ExecutionException e) {
                System.out.println("Run " + runNumber + ": matching failed: " + e.getCause().getMessage());
            }
        }

        executorService.shutdown();

        long endTime = System.nanoTime();
        double elapsedSeconds = (endTime - startTime) / 1_000_000_000.0;
        double throughput = matchedCount / elapsedSeconds;

        System.out.println("Run " + runNumber + ": matched " + matchedCount +
                " orders in " + elapsedSeconds + " seconds. Throughput: " +
                throughput + " matches/second");

        return throughput;
    }
}