package com.interview.TaskManager.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import java.util.stream.Collectors;

public class BusinessException extends RuntimeException {
    private HttpStatus errorCode;
    private String errorMessage;

    public BusinessException(String errorMessage, HttpStatus errorCode) {
        super(errorMessage);
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    public BusinessException(String message) {
        super(message);
        this.errorMessage = message;
        this.errorCode = HttpStatus.BAD_REQUEST;
    }

    public static String extractErrorMessage(BindingResult errorResult) {
        return errorResult.getAllErrors().stream()
                .map(ObjectError::getDefaultMessage)
                .collect(Collectors.joining(", "));
    }


    public HttpStatus getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(HttpStatus errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}