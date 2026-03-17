package org.thrd.demo.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.thrd.demo.service.BankAccountSyn;
@Component
public class Customer1Syn extends Thread
{
    @Autowired
    BankAccountSyn accountSyn;
    public void run()
    {
        accountSyn.setBalance(500); //Set initial balance to account 1
        accountSyn.withdraw(200); // Withdraw from account 1
        accountSyn.deposit(100);// Deposit to account 1
        BankAccountSyn.recordTransaction();
    }
}
