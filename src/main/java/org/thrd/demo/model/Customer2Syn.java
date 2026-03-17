package org.thrd.demo.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.thrd.demo.service.BankAccountSyn;
@Component
public class Customer2Syn extends Thread
{
    @Autowired
    BankAccountSyn accountSyn;
    public void run()
    {
        accountSyn.setBalance(1000); //Set initial balance to account 2
        accountSyn.withdraw(300); // Withdraw from account 2
        accountSyn.deposit(200); // Deposit to account 2
        BankAccountSyn.recordTransaction();
    }
}
