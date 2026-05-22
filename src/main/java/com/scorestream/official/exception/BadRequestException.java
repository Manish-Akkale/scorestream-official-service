package com.scorestream.official.exception;

import org.springframework.http.HttpStatus;

public class BadRequestException extends BaseException {

    public BadRequestException(String message) {
        super(
                message,
                ErrorCode.BAD_REQUEST,
                HttpStatus.BAD_REQUEST
        );
    }
}