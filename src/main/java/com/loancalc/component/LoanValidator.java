package com.loancalc.component;

import com.loancalc.interfaces.ILoanValidator; // Crucial import!
import java.util.ArrayList;
import java.util.List;

public class LoanValidator implements ILoanValidator {
    private List<String> validationErrors = new ArrayList<>();

    @Override
    public boolean validate(double principal, double annualRate, int termMonths) {
        validationErrors.clear();
        if (principal <= 0) validationErrors.add("Principal must be > 0");
        if (annualRate < 0) validationErrors.add("Rate cannot be negative");
        if (termMonths <= 0) validationErrors.add("Term must be > 0");
        return validationErrors.isEmpty();
    }

    @Override
    public List<String> getValidationErrors() {
        return new ArrayList<>(validationErrors);
    }
}