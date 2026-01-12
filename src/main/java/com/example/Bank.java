package com.example;

class Bank {
    public String customerID;
    public int AccountNumber;

    // Constructor to help initialize data as per requirement 1.4
    public Bank(String regNo, int accNo) {
        this.customerID = regNo;
        this.AccountNumber = accNo;
    }
}