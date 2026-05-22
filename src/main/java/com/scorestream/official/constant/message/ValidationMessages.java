package com.scorestream.official.constant.message;

public final class ValidationMessages {

    private ValidationMessages() {
    }

    /*
     * =========================================
     * COMMON
     * =========================================
     */

    public static final String REQUIRED = "is required";
    public static final String MUST_NOT_BE_BLANK = "must not be blank";
    public static final String MUST_NOT_BE_NULL = "must not be null";
    public static final String MUST_NOT_BE_EMPTY = "must not be empty";
    public static final String INVALID_ID = "Invalid id";
    public static final String INVALID_STATUS = "Invalid status";

    /*
     * =========================================
     * OFFICIAL
     * =========================================
     */

    public static final String OFFICIAL_NAME_REQUIRED = "Official name is required";
    public static final String OFFICIAL_NAME_MAX = "Official name must not exceed 150 characters";
    public static final String OFFICIAL_COUNTRY_MAX = "Country must not exceed 100 characters";
    public static final String OFFICIAL_COUNTRY_CODE_MAX = "Country code must not exceed 10 characters";
    public static final String OFFICIAL_PROFILE_IMAGE_URL_MAX = "Profile image URL must not exceed 500 characters";
}