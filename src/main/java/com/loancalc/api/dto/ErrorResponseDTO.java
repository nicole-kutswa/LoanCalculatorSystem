package com.loancalc.api.dto;
import java.util.List;

public class ErrorResponseDTO {
    private Integer status;
    private String error;
    private List<String> messages;

    public ErrorResponseDTO() {}
    public ErrorResponseDTO(Integer s, String e, List<String> m) {
        this.status = s; this.error = e; this.messages = m;
    }

    // Getters and Setters
    public Integer getStatus() { return status; }
    public void setStatus(Integer s) { this.status = s; }
    public String getError() { return error; }
    public void setError(String e) { this.error = e; }
    public List<String> getMessages() { return messages; }
    public void setMessages(List<String> m) { this.messages = m; }
}