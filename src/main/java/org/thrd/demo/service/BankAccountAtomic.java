package org.thrd.demo.service;

import java.util.concurrent.atomic.AtomicInteger;

public class BankAccountAtomic {
    private double balance;
    private static AtomicInteger transactionCount = new AtomicInteger(0); // Atomic counter
    public BankAccountAtomic(double balance) {
        this.balance = balance;
    }
    public void withdraw(double amount) {
        synchronized (this) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Withdrawn: " + amount + ", New Balance: " + balance);
            } else {
                System.out.println("Insufficient balance for withdrawal of: " + amount);
            }
        }
    }
    public void deposit(double amount) {
        synchronized (this) {
            balance += amount;
            System.out.println("Deposited: " + amount + ", New Balance: " + balance);
        }
    }
    public static void recordTransaction() {
        transactionCount.incrementAndGet(); // Atomic operation
        System.out.println("Total Transactions: " + transactionCount);
    }
}