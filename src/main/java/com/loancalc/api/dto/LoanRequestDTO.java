package com.loancalc.api.dto;

import jakarta.validation.constraints.*;
public class LoanRequestDTO {
    @NotNull(message = "Principal is required")
    private Double principal;

    @NotNull(message = "Rate is required")
    private Double annualInterestRate;

    @NotNull(message = "Term is required")
    private Integer termMonths;

    // Default Constructor
    public LoanRequestDTO() {}

    // Getters and Setters
    public Double getPrincipal() { return principal; }
    public void setPrincipal(Double principal) { this.principal = principal; }
    public Double getAnnualInterestRate() { return annualInterestRate; }
    public void setAnnualInterestRate(Double rate) { this.annualInterestRate = rate; }
    public Integer getTermMonths() { return termMonths; }
    public void setTermMonths(Integer termMonths) { this.termMonths = termMonths; }
}