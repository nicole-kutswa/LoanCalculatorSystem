package com.loancalc.model;

public class AmortizationEntry {
    private int month;
    private double payment;
    private double principalPayment;
    private double interestPayment;
    private double remainingBalance;

    // Default Constructor (Required for some JSON mappers)
    public AmortizationEntry() {}

    // Parameterized Constructor
    public AmortizationEntry(int month, double payment, double principalPayment,
                             double interestPayment, double remainingBalance) {
        this.month = month;
        this.payment = payment;
        this.principalPayment = principalPayment;
        this.interestPayment = interestPayment;
        this.remainingBalance = remainingBalance;
    }

    // Getters - These allow the Service to "Read" the data
    public int getMonth() { return month; }
    public double getPayment() { return payment; }
    public double getPrincipalPayment() { return principalPayment; }
    public double getInterestPayment() { return interestPayment; }
    public double getRemainingBalance() { return remainingBalance; }

    // Setters - These allow the Component to "Write" the data
    public void setMonth(int month) { this.month = month; }
    public void setPayment(double payment) { this.payment = payment; }
    public void setPrincipalPayment(double principalPayment) { this.principalPayment = principalPayment; }
    public void setInterestPayment(double interestPayment) { this.interestPayment = interestPayment; }
    public void setRemainingBalance(double remainingBalance) { this.remainingBalance = remainingBalance; }

    @Override
    public String toString() {
        return String.format("Month %d: Payment=%.2f, Principal=%.2f, Interest=%.2f, Balance=%.2f",
                month, payment, principalPayment, interestPayment, remainingBalance);
    }
}