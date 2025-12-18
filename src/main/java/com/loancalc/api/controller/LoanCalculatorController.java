package com.loancalc.api.controller;

import com.loancalc.api.dto.LoanRequestDTO;
import com.loancalc.api.dto.LoanResponseDTO;
import com.loancalc.api.service.LoanCalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/loan")
@CrossOrigin(origins = "*")
public class LoanCalculatorController {

    @Autowired
    private LoanCalculatorService loanService;

    // Existing endpoint for basic calculation
    @PostMapping("/calculate")
    public ResponseEntity<LoanResponseDTO> calculate(@Valid @RequestBody LoanRequestDTO request) {
        LoanResponseDTO response = loanService.calculateLoan(request);
        return ResponseEntity.ok(response);
    }

    // NEW ENDPOINT: This one provides the Amortization Schedule for the Web Portal
    @PostMapping("/calculate-with-schedule")
    public ResponseEntity<LoanResponseDTO> calculateWithSchedule(@Valid @RequestBody LoanRequestDTO request) {
        // We use the same service, ensuring the response DTO includes the 'schedule' list
        LoanResponseDTO response = loanService.calculateLoan(request);
        return ResponseEntity.ok(response);
    }
}