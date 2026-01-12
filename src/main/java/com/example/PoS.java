package com.example;

class PoS extends Bank {
    public boolean QR_available;
    public float maximum_purchase;

    public PoS(String regNo, int accNo, boolean qrAvail, float maxPurch) {
        super(regNo, accNo);
        this.QR_available = qrAvail;
        this.maximum_purchase = maxPurch;
    }

    public void swipe_card() {
        // Requirement 1.3
        System.out.println("Card swiped in the PoS machine by " + this.customerID);
    }

    public void pin() {
        System.out.println("PIN verification successful.");
    }

    public void bill() {
        System.out.println("Generating bill for customer: " + this.customerID);
    }
}