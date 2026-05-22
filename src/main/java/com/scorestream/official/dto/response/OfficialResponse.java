package com.scorestream.official.dto.response;

import java.util.UUID;

public record OfficialResponse(

        Long id,
        UUID externalRefId,

        String name,

        String country,
        String countryCode,

        String profileImageUrl,

        boolean active
) {
}