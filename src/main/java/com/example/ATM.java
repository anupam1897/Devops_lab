package com.example;

class ATM extends Bank {
    public boolean deposit_available;
    public int maximum_transaction;

    public ATM(String regNo, int accNo, boolean depAvail, int maxTrans) {
        super(regNo, accNo);
        this.deposit_available = depAvail;
        this.maximum_transaction = maxTrans;
    }

    public void withdraw() {
        // Requirement 1.2
        System.out.println("withdraw request initiated by " + this.customerID);
    }

    public void deposit() {
        System.out.println("Deposit successful for account: " + this.AccountNumber);
    }
}