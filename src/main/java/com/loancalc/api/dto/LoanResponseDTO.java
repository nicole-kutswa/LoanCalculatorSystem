package com.loancalc.api.dto;

import java.util.List;

public class LoanResponseDTO {
    private Double monthlyPayment;
    private Double totalInterest;
    private Double totalPayment;
    private String message;

    // This is the "Magic" list that powers your Web Portal table!
    private List<AmortizationEntryDTO> schedule;

    public LoanResponseDTO() {}

    // Getters and Setters
    public Double getMonthlyPayment() { return monthlyPayment; }
    public void setMonthlyPayment(Double m) { this.monthlyPayment = m; }

    public Double getTotalInterest() { return totalInterest; }
    public void setTotalInterest(Double i) { this.totalInterest = i; }

    public Double getTotalPayment() { return totalPayment; }
    public void setTotalPayment(Double t) { this.totalPayment = t; }

    public String getMessage() { return message; }
    public void setMessage(String msg) { this.message = msg; }

    public List<AmortizationEntryDTO> getSchedule() { return schedule; }
    public void setSchedule(List<AmortizationEntryDTO> schedule) { this.schedule = schedule; }
}