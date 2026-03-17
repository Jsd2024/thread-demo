package org.thrd.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.thrd.demo.model.*;
import org.thrd.demo.service.BankAccountAtomic;
import org.thrd.demo.service.BankAccountLock;

@RequestMapping("/api")
@RestController
public class ClientController {

    @Autowired
    Customer1Syn customer1Syn;
    @Autowired
    Customer2Syn customer2Syn;

    @Autowired
    Customer1Atomic customer1Atomic;
    @Autowired
    Customer2Atomic customer2Atomic;

    @RequestMapping("/syn")
    public void bankMgmtSyn()
    {
        customer1Syn.setName("Account-1-customer1Syn");
        customer2Syn.setName("Account-2-customer2Syn");
        customer1Syn.start();
        customer2Syn.start();
    }
    @RequestMapping("/atomic")
    public void bankMgmtAtomic()
    {
        customer1Atomic.setName("Account-1-customer1Atomic");
        customer2Atomic.setName("Account-2-customer2Atomic");
        customer1Atomic.start();
        customer2Atomic.start();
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
