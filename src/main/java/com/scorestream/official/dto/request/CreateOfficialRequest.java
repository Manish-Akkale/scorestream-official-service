package com.scorestream.official.dto.request;

import com.scorestream.official.constant.message.ValidationMessages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateOfficialRequest(

        @NotBlank(message = ValidationMessages.OFFICIAL_NAME_REQUIRED)
        @Size(max = 150, message = ValidationMessages.OFFICIAL_NAME_MAX)
        String name,

        @Size(max = 100, message = ValidationMessages.OFFICIAL_COUNTRY_MAX)
        String country,

        @Size(max = 10, message = ValidationMessages.OFFICIAL_COUNTRY_CODE_MAX)
        String countryCode,

        @Size(max = 500, message = ValidationMessages.OFFICIAL_PROFILE_IMAGE_URL_MAX)
        String profileImageUrl
) {
}