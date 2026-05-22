package com.scorestream.official.constant.api;

public final class ApiPaths {

    private ApiPaths() {
    }

    public static final String API_V1 = "/api/v1";

    public static final String OFFICIALS = API_V1 + "/officials";
    public static final String OFFICIAL_BY_ID =  "/{id}";
    public static final String OFFICIAL_ACTIVATE =  "/{id}/activate";
    public static final String OFFICIAL_DEACTIVATE =  "/{id}/deactivate";
}