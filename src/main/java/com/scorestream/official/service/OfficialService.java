package com.scorestream.official.service;

import com.scorestream.official.dto.request.CreateOfficialRequest;
import com.scorestream.official.dto.request.UpdateOfficialRequest;
import com.scorestream.official.dto.response.OfficialResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OfficialService {

    OfficialResponse createOfficial(CreateOfficialRequest request);

    OfficialResponse getOfficialById(Long id);

    Page<OfficialResponse> getAllOfficials(Pageable pageable);

    OfficialResponse updateOfficial(Long id, UpdateOfficialRequest request);

    void activateOfficial(Long id);

    void deactivateOfficial(Long id);
}