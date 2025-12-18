package com.loancalc.component;

import java.util.EventListener;

public interface LoanCalculatorListener extends EventListener {
    void onCalculationComplete(LoanCalculatorEvent event);
    void onValidationError(LoanCalculatorEvent event);
    void onPaymentScheduleGenerated(LoanCalculatorEvent event);
}