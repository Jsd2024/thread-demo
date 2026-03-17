package org.thrd.demo.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.thrd.demo.service.BankAccountAtomic;

@Component

public class Customer2Atomic extends Thread
{
    @Autowired
    BankAccountAtomic accountAtomic;
    public void run()
    {
        accountAtomic.setBalance(1000); //Set initial balance to account 1
        accountAtomic.withdraw(300); // Withdraw from account 1
        accountAtomic.deposit(200);// Deposit to account 1
        BankAccountAtomic.recordTransaction();
    }
}
