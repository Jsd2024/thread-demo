package org.thrd.demo.model;

import org.thrd.demo.service.BankAccountLock;

public class WithdrawTask implements Runnable {
    private BankAccountLock account;
    private double amount;

    public WithdrawTask(BankAccountLock account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    @Override
    public void run() {
        account.withdraw(amount);
    }
}