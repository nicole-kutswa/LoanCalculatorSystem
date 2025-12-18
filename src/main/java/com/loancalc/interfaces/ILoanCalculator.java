package com.loancalc.interfaces; // Ensure this matches the folder!

import com.loancalc.model.AmortizationEntry;
import com.loancalc.component.LoanCalculatorListener;
import java.util.List;

public interface ILoanCalculator {
    double calculateMonthlyPayment(double principal, double annualRate, int termMonths);
    double calculateTotalInterest(double principal, double monthlyPayment, int termMonths);
    List<AmortizationEntry> generateAmortizationSchedule(double principal, double annualRate,
                                                         int termMonths, double monthlyPayment);
    void addEventListener(LoanCalculatorListener listener);
    void removeEventListener(LoanCalculatorListener listener);
}