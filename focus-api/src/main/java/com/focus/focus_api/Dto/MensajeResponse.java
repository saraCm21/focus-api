package com.focus.focus_api.Dto;

public class MensajeResponse {
    private String message;

    public MensajeResponse() {
    }

    public MensajeResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
