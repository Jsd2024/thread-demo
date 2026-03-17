package org.thrd.demo.service;

import lombok.Data;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Data
@Scope("prototype")
public class BankAccountSyn {
    private double balance;
    private static int transactionCount = 0; // Shared among all instances of BankAccountSyn



    // Instance synchronized method for individual account transactions
    public synchronized void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: by " + Thread.currentThread().getName()  + "=>"+  amount + ", New Balance: " + balance);
        } else {
            System.out.println("Insufficient balance for withdrawal of: " + amount);
        }
    }

    // Instance synchronized method for individual account transactions
    public synchronized void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: by " + Thread.currentThread().getName()  + "=>"+ amount + ", New Balance: " + balance);
    }

    // Static synchronized method to control overall transaction count
    public static synchronized void recordTransaction() {
        transactionCount++;
        System.out.println("Total Transactions: " + transactionCount);
    }
}

