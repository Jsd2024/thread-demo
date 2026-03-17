package org.thrd.demo.service;

import lombok.Data;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;
@Component
@Data
@Scope("prototype")
public class BankAccountAtomic {
    private double balance;
    private static AtomicInteger transactionCount = new AtomicInteger(0); // Atomic counter

    public void withdraw(double amount) {
        synchronized (this) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Withdrawn: by " + Thread.currentThread().getName()  + "=>"+  amount + ", New Balance: " + balance);
            } else {
                System.out.println("Insufficient balance for withdrawal of: " + amount);
            }
        }
    }
    public void deposit(double amount) {
        synchronized (this) {
            balance += amount;
            System.out.println("Deposited: by " + Thread.currentThread().getName()  + "=>"+  amount + ", New Balance: " + balance);
        }
    }
    public static void recordTransaction() {
        transactionCount.incrementAndGet(); // Atomic operation
        System.out.println("Total Transactions: " + transactionCount);
    }
}