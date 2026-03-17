package org.thrd.demo.model;

import org.thrd.demo.service.BankAccountLock;

public class DepositTask implements Runnable {
    private BankAccountLock account;
    private double amount;

    public DepositTask(BankAccountLock account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    @Override
    public void run() {
        account.deposit(amount);
    }
}