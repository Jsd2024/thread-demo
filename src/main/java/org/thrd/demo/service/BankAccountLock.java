package org.thrd.demo.service;

import java.util.concurrent.locks.ReentrantLock;

public class BankAccountLock {
    private double balance;
    private final ReentrantLock lock = new ReentrantLock(); // ReentrantLock for thread safety

    // Constructor to initialize the balance
    public BankAccountLock(double initialBalance) {
        this.balance = initialBalance;
    }

    // Method to deposit money into the account (thread-safe)
    public void deposit(double amount) {
        lock.lock(); // Locking the account for thread safety
        try {
            balance += amount;
            System.out.println(Thread.currentThread().getName() + " deposited " + amount + ". New balance: " + balance);
        } finally {
            lock.unlock(); // Ensure the lock is released after operation
        }
    }

    // Method to withdraw money from the account (thread-safe)
    public void withdraw(double amount) {
        lock.lock(); // Locking the account for thread safety
        try {
            if (balance >= amount) {
                balance -= amount;
                System.out.println(Thread.currentThread().getName() + " withdrew " + amount + ". New balance: " + balance);
            } else {
                System.out.println(Thread.currentThread().getName() + " insufficient funds. Balance: " + balance);
            }
        } finally {
            lock.unlock(); // Ensure the lock is released after operation
        }
    }

    // Method to get the current balance
    public double getBalance() {
        return balance;
    }
}