package org.thrd.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.thrd.demo.model.DepositTask;
import org.thrd.demo.model.WithdrawTask;
import org.thrd.demo.service.BankAccountAtomic;
import org.thrd.demo.service.BankAccountLock;
import org.thrd.demo.service.BankAccountSyn;

@RequestMapping("/api")
@RestController
public class ClientController {

    @RequestMapping("/syn")
    public void bankMgmtSyn()
    {
        BankAccountSyn account1 = new BankAccountSyn(500);
        BankAccountSyn account2 = new BankAccountSyn(1000);
// Thread 1: Customer 1 withdrawing from account1
        Thread customer1 = new Thread(() -> {
            account1.withdraw(200); // Withdraw from account 1
            account1.deposit(100); // Deposit to account 1
            BankAccountSyn.recordTransaction(); // Update transaction count (shared)
        });
// Thread 2: Customer 2 withdrawing from account2
        Thread customer2 = new Thread(() -> {
            account2.withdraw(300); // Withdraw from account 2
            account2.deposit(200); // Deposit to account 2
            BankAccountSyn.recordTransaction(); // Update transaction count (shared)
        });
        customer1.start();
        customer2.start();
    }
    @RequestMapping("/atomic")
    public void bankMgmtAtomic()
    {
        BankAccountAtomic account1 = new BankAccountAtomic(500);
        BankAccountAtomic account2 = new BankAccountAtomic(1000);
// Thread 1: Customer 1 withdrawing from account1
        Thread customer1 = new Thread(() -> {
            account1.withdraw(200); // Withdraw from account 1
            account1.deposit(100); // Deposit to account 1
            BankAccountAtomic.recordTransaction(); // Update transaction count (shared)
        });
// Thread 2: Customer 2 withdrawing from account2
        Thread customer2 = new Thread(() -> {
            account2.withdraw(300); // Withdraw from account 2
            account2.deposit(200); // Deposit to account 2
            BankAccountAtomic.recordTransaction(); // Update transaction count (shared)
        });
        customer1.start();
        customer2.start();
    }


    @RequestMapping("/lock")
    public void bankMgmtLock() {
        // Create a BankAccount with initial balance of 1000
        BankAccountLock account = new BankAccountLock(1000.00);

        // Create multiple threads that perform deposit and withdrawal operations
        Thread t1 = new Thread(new DepositTask(account, 500.00), "Thread-1");
        Thread t2 = new Thread(new WithdrawTask(account, 700.00), "Thread-2");
        Thread t3 = new Thread(new WithdrawTask(account, 400.00), "Thread-3");
        Thread t4 = new Thread(new DepositTask(account, 300.00), "Thread-4");

        // Start the threads
        t1.start();
        t2.start();
        t3.start();
        t4.start();

        // Wait for all threads to finish execution
        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // Print the final balance
        System.out.println("Final balance: " + account.getBalance());
    }


}
