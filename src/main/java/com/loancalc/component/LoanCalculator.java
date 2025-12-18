package com.loancalc.component;

import com.loancalc.model.*;
import com.loancalc.interfaces.ILoanCalculator;
import com.loancalc.interfaces.ILoanValidator;
import java.util.ArrayList;
import java.util.List;

public class LoanCalculator implements ILoanCalculator {

    private double principal;
    private double annualInterestRate;
    private int termMonths;
    private ILoanValidator validator;
    private List<LoanCalculatorListener> listeners;

    public LoanCalculator() {
        this.validator = new LoanValidator();
        this.listeners = new ArrayList<>();
    }

    // PROPERTY GETTERS AND SETTERS
    public double getPrincipal() { return principal; }
    public void setPrincipal(double principal) { this.principal = principal; }

    public double getAnnualInterestRate() { return annualInterestRate; }
    public void setAnnualInterestRate(double rate) { this.annualInterestRate = rate; }

    public int getTermMonths() { return termMonths; }
    public void setTermMonths(int termMonths) { this.termMonths = termMonths; }

    // EVENT MANAGEMENT
    @Override
    public void addEventListener(LoanCalculatorListener listener) {
        if (!listeners.contains(listener)) listeners.add(listener);
    }

    @Override
    public void removeEventListener(LoanCalculatorListener listener) {
        listeners.remove(listener);
    }

    private void fireCalculationComplete(LoanDetails details) {
        LoanCalculatorEvent event = new LoanCalculatorEvent(this, "CALCULATION_COMPLETE",
                details, "Calculation completed successfully");
        for (LoanCalculatorListener listener : listeners) listener.onCalculationComplete(event);
    }

    private void fireValidationError(String errorMessage) {
        LoanCalculatorEvent event = new LoanCalculatorEvent(this, "VALIDATION_ERROR",
                null, errorMessage);
        for (LoanCalculatorListener listener : listeners) listener.onValidationError(event);
    }

    private void fireScheduleGenerated(LoanDetails details) {
        LoanCalculatorEvent event = new LoanCalculatorEvent(this, "SCHEDULE_GENERATED",
                details, "Amortization schedule generated");
        for (LoanCalculatorListener listener : listeners) listener.onPaymentScheduleGenerated(event);
    }

    // CORE METHODS
    @Override
    public double calculateMonthlyPayment(double principal, double annualRate, int termMonths) {
        if (!validator.validate(principal, annualRate, termMonths)) {
            String errors = String.join("; ", validator.getValidationErrors());
            fireValidationError(errors);
            throw new IllegalArgumentException("Validation failed: " + errors);
        }

        double monthlyRate = annualRate / 12.0 / 100.0;
        double monthlyPayment;

        if (monthlyRate == 0) {
            monthlyPayment = principal / termMonths;
        } else {
            double numerator = monthlyRate * Math.pow(1 + monthlyRate, termMonths);
            double denominator = Math.pow(1 + monthlyRate, termMonths) - 1;
            monthlyPayment = principal * (numerator / denominator);
        }

        return Math.round(monthlyPayment * 100.0) / 100.0;
    }

    @Override
    public double calculateTotalInterest(double principal, double monthlyPayment, int termMonths) {
        double totalPaid = monthlyPayment * termMonths;
        double totalInterest = totalPaid - principal;
        return Math.round(totalInterest * 100.0) / 100.0;
    }

    @Override
    public List<AmortizationEntry> generateAmortizationSchedule(double principal, double annualRate,
                                                                int termMonths, double monthlyPayment) {
        List<AmortizationEntry> schedule = new ArrayList<>();
        double remainingBalance = principal;
        double monthlyRate = annualRate / 12.0 / 100.0;

        for (int month = 1; month <= termMonths; month++) {
            double interestPayment = remainingBalance * monthlyRate;
            double principalPayment = monthlyPayment - interestPayment;

            if (month == termMonths) {
                principalPayment = remainingBalance;
                remainingBalance = 0;
            } else {
                remainingBalance -= principalPayment;
            }

            // Creating the entry using your fixed model structure
            AmortizationEntry entry = new AmortizationEntry(
                    month,
                    Math.round(monthlyPayment * 100.0) / 100.0,
                    Math.round(principalPayment * 100.0) / 100.0,
                    Math.round(interestPayment * 100.0) / 100.0,
                    Math.round(Math.max(remainingBalance, 0) * 100.0) / 100.0
            );

            schedule.add(entry);
        }

        return schedule;
    }

    // FIXED: This method now populates EVERYTHING needed for the Web Portal
    public LoanDetails calculateLoan(double principal, double annualRate, int termMonths) {
        this.principal = principal;
        this.annualInterestRate = annualRate;
        this.termMonths = termMonths;

        LoanDetails details = new LoanDetails(principal, annualRate, termMonths);

        // Calculate summary values
        double monthlyPayment = calculateMonthlyPayment(principal, annualRate, termMonths);
        double totalInterest = calculateTotalInterest(principal, monthlyPayment, termMonths);
        double totalPayment = Math.round((monthlyPayment * termMonths) * 100.0) / 100.0;

        details.setMonthlyPayment(monthlyPayment);
        details.setTotalInterest(totalInterest);
        details.setTotalPayment(totalPayment);

        // IMPORTANT FIX: Generate the schedule and attach it to the details object
        List<AmortizationEntry> schedule = generateAmortizationSchedule(principal, annualRate, termMonths, monthlyPayment);
        details.setSchedule(schedule);

        fireCalculationComplete(details);
        return details;
    }

    public List<AmortizationEntry> getFullAmortizationSchedule() {
        if (principal <= 0 || termMonths <= 0) {
            throw new IllegalStateException("Loan details not set. Call calculateLoan first.");
        }
        double monthlyPayment = calculateMonthlyPayment(principal, annualInterestRate, termMonths);
        return generateAmortizationSchedule(principal, annualInterestRate, termMonths, monthlyPayment);
    }
}