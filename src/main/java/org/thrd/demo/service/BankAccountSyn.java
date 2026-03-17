package org.thrd.demo.service;

public class BankAccountSyn {
    private double balance;
    private static int transactionCount = 0; // Shared among all instances of BankAccountSyn

    public BankAccountSyn(double balance) {
        this.balance = balance;
    }

    // Instance synchronized method for individual account transactions
    public synchronized void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Insufficient balance for withdrawal of: " + amount);
        }
    }

    // Instance synchronized method for individual account transactions
    public synchronized void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ", New Balance: " + balance);
    }

    // Static synchronized method to control overall transaction count
    public static synchronized void recordTransaction() {
        transactionCount++;
        System.out.println("Total Transactions: " + transactionCount);
    }
}

//public class BankApp {
//    public static void main(String[] args) {
//        BankAccountSyn account1 = new BankAccountSyn(500);
//        BankAccountSyn account2 = new BankAccountSyn(1000);
//// Thread 1: Customer 1 withdrawing from account1
//        Thread customer1 = new Thread(() -> {
//            account1.withdraw(200); // Withdraw from account 1
//            account1.deposit(100); // Deposit to account 1
//            BankAccountSyn.recordTransaction(); // Update transaction count (shared)
//        });
//// Thread 2: Customer 2 withdrawing from account2
//        Thread customer2 = new Thread(() -> {
//            account2.withdraw(300); // Withdraw from account 2
//            account2.deposit(200); // Deposit to account 2
//            BankAccountSyn.recordTransaction(); // Update transaction count (shared)
//        });
//        customer1.start();
//        customer2.start();
//    }
//}