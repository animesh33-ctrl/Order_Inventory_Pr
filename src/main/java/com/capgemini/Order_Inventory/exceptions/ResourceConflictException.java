package com.capgemini.Order_Inventory.exceptions;

import org.springframework.http.HttpStatus;

public class ResourceConflictException extends ApiException {
    public ResourceConflictException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
