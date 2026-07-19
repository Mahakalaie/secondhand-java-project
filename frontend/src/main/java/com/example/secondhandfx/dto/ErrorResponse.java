package com.example.secondhandfx.dto;

import java.util.Map;

public class ErrorResponse {

    private String message;
    private Integer status;
    private Map<String, String> errors;

    public ErrorResponse() {
    }

    public String getMessage() {
        return message;
    }

    public Integer getStatus() {
        return status;
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public String toDisplayText() {
        StringBuilder sb = new StringBuilder();

        if (message != null) {
            sb.append(message);
        }

        if (errors != null && !errors.isEmpty()) {
            for (Map.Entry<String, String> entry : errors.entrySet()) {
                sb.append("\n- ").append(entry.getKey()).append(": ").append(entry.getValue());
            }
        }

        if (sb.length() == 0) {
            sb.append("Request failed");
        }

        return sb.toString();
    }
}
