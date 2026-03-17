package org.thrd.demo.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.thrd.demo.service.BankAccountAtomic;

@Component

public class Customer1Atomic extends Thread
{
    @Autowired
    BankAccountAtomic accountAtomic;
    public void run()
    {
        accountAtomic.setBalance(500); //Set initial balance to account 1
        accountAtomic.withdraw(200); // Withdraw from account 1
        accountAtomic.deposit(100);// Deposit to account 1
        BankAccountAtomic.recordTransaction();
    }
}
