package com.loancalc.component;

import com.loancalc.model.LoanDetails;
import java.util.EventObject;

public class LoanCalculatorEvent extends EventObject {
    private String eventType;
    private LoanDetails loanDetails;
    private String message;

    public LoanCalculatorEvent(Object source, String eventType, LoanDetails details, String message) {
        super(source);
        this.eventType = eventType;
        this.loanDetails = details;
        this.message = message;
    }

    public String getEventType() { return eventType; }
    public LoanDetails getLoanDetails() { return loanDetails; }
    public String getMessage() { return message; }
}
