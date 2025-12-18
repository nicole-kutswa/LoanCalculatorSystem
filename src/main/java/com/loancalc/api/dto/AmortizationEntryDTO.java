package com.loancalc.api.dto;

public class AmortizationEntryDTO {
    private Integer month;
    private Double principalPayment; // Added this
    private Double interestPayment;  // Added this
    private Double remainingBalance;

    public AmortizationEntryDTO() {}

    public AmortizationEntryDTO(Integer m, Double principal, Double interest, Double b) {
        this.month = m;
        this.principalPayment = principal;
        this.interestPayment = interest;
        this.remainingBalance = b;
    }

    // Getters and Setters
    public Integer getMonth() { return month; }
    public void setMonth(Integer m) { this.month = m; }

    public Double getPrincipalPayment() { return principalPayment; }
    public void setPrincipalPayment(Double p) { this.principalPayment = p; }

    public Double getInterestPayment() { return interestPayment; }
    public void setInterestPayment(Double i) { this.interestPayment = i; }

    public Double getRemainingBalance() { return remainingBalance; }
    public void setRemainingBalance(Double b) { this.remainingBalance = b; }
}