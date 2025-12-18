package com.loancalc.api.service;

import com.loancalc.api.dto.*;
import com.loancalc.component.LoanCalculator;
import com.loancalc.model.LoanDetails;
import com.loancalc.model.AmortizationEntry;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LoanCalculatorService {

    private final LoanCalculator calculator = new LoanCalculator();

    public LoanResponseDTO calculateLoan(LoanRequestDTO request) {
        // 1. REUSE your existing component logic
        LoanDetails details = calculator.calculateLoan(
                request.getPrincipal(),
                request.getAnnualInterestRate(),
                request.getTermMonths()
        );

        LoanResponseDTO response = new LoanResponseDTO();
        response.setMonthlyPayment(details.getMonthlyPayment());
        response.setTotalInterest(details.getTotalInterest());
        response.setTotalPayment(details.getTotalPayment());
        response.setMessage("Calculation successful");

        // 2. THE FIX: Map the internal schedule to the DTO list for the Web Portal
        if (details.getSchedule() != null) {
            List<AmortizationEntryDTO> dtoList = details.getSchedule().stream()
                    .map(entry -> new AmortizationEntryDTO(
                            entry.getMonth(),
                            entry.getPrincipalPayment(),
                            entry.getInterestPayment(),
                            entry.getRemainingBalance()
                    ))
                    .collect(Collectors.toList());

            response.setSchedule(dtoList);
        }

        return response;
    }
}