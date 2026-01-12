package com.example;

public class BankOperation {
    public static void main(String[] args) {
        // Replace with your actual VIT Register Number
        String myRegisterNumber = "25MCS0012"; 
        
        System.out.println("--- ATM Operation ---");
        ATM myATM = new ATM(myRegisterNumber, 123456789, true, 20000);
        myATM.withdraw();

        System.out.println("\n--- PoS Operation ---");
        PoS myPoS = new PoS(myRegisterNumber, 123456789, false, 5000.50f);
        myPoS.swipe_card();
    }
}