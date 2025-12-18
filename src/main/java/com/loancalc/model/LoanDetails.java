package com.loancalc.model;

import java.util.List; // Added import for the schedule list
import java.util.ArrayList;

public class LoanDetails {
    private double principal;
    private double annualInterestRate;
    private int termMonths;
    private double monthlyPayment;
    private double totalInterest;
    private double totalPayment;

    // 1. ADD THIS: The container for the monthly breakdown
    private List<AmortizationEntry> schedule = new ArrayList<>();

    public LoanDetails(double principal, double annualInterestRate, int termMonths) {
        this.principal = principal;
        this.annualInterestRate = annualInterestRate;
        this.termMonths = termMonths;
    }

    // 2. ADD THESE: Getter and Setter for the schedule
    public List<AmortizationEntry> getSchedule() {
        return schedule;
    }

    public void setSchedule(List<AmortizationEntry> schedule) {
        this.schedule = schedule;
    }

    // Standard Getters and Setters
    public double getPrincipal() { return principal; }
    public void setPrincipal(double principal) { this.principal = principal; }

    public double getAnnualInterestRate() { return annualInterestRate; }
    public void setAnnualInterestRate(double rate) { this.annualInterestRate = rate; }

    public int getTermMonths() { return termMonths; }
    public void setTermMonths(int termMonths) { this.termMonths = termMonths; }

    public double getMonthlyPayment() { return monthlyPayment; }
    public void setMonthlyPayment(double monthlyPayment) { this.monthlyPayment = monthlyPayment; }

    public double getTotalInterest() { return totalInterest; }
    public void setTotalInterest(double totalInterest) { this.totalInterest = totalInterest; }

    public double getTotalPayment() { return totalPayment; }
    public void setTotalPayment(double totalPayment) { this.totalPayment = totalPayment; }
}