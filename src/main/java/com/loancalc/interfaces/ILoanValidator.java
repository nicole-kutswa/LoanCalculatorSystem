package com.loancalc.interfaces;

import java.util.List;

public interface ILoanValidator {
    boolean validate(double principal, double annualRate, int termMonths);
    List<String> getValidationErrors();
}