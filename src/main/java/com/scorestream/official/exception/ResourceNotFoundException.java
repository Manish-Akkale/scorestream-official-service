package com.scorestream.official.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends BaseException {

    public ResourceNotFoundException(String message) {
        super(
                message,
                ErrorCode.NOT_FOUND,
                HttpStatus.NOT_FOUND
        );
    }
}