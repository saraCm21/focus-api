package com.focus.focus_api.Dto;

public class LoginResponse {
    private boolean success;
    private String message;
    private String token;

    public LoginResponse(String message, boolean success, String token) {
        this.message = message;
        this.success = success;
        this.token = token;
    }

    // Getters y setters
    public boolean isSuccess() { 
        return success; 
    }
    public void setSuccess(boolean success) { 
        this.success = success; 
    }

    public String getMessage() { 
        return message; 
    }
    public void setMessage(String message) { 
        this.message = message; 
    }

    public String getToken() { 
        return token; 
    }
    public void setToken(String token) { 
        this.token = token; 
    }
}

