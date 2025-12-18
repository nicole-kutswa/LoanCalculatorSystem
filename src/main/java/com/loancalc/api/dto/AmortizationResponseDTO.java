package com.loancalc.api.dto;
import java.util.List;

public class AmortizationResponseDTO {
    private LoanResponseDTO loanDetails;
    private List<AmortizationEntryDTO> schedule;

    public AmortizationResponseDTO() {}
    public LoanResponseDTO getLoanDetails() { return loanDetails; }
    public void setLoanDetails(LoanResponseDTO d) { this.loanDetails = d; }
    public List<AmortizationEntryDTO> getSchedule() { return schedule; }
    public void setSchedule(List<AmortizationEntryDTO> s) { this.schedule = s; }
}