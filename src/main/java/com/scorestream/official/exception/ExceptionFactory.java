package com.scorestream.official.exception;

import com.scorestream.official.constant.message.ErrorMessages;

public final class ExceptionFactory {

    private ExceptionFactory() {
    }

    public static ResourceNotFoundException officialNotFound() {
        return new ResourceNotFoundException(ErrorMessages.OFFICIAL_NOT_FOUND);
    }
}