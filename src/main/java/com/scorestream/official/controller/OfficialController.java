package com.scorestream.official.controller;

import com.scorestream.official.constant.api.ApiPaths;
import com.scorestream.official.constant.message.SuccessMessages;
import com.scorestream.official.dto.request.CreateOfficialRequest;
import com.scorestream.official.dto.request.UpdateOfficialRequest;
import com.scorestream.official.dto.response.ApiResponse;
import com.scorestream.official.dto.response.OfficialResponse;
import com.scorestream.official.service.OfficialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.OFFICIALS)
@RequiredArgsConstructor
public class OfficialController {

    private final OfficialService officialService;

    @PostMapping
    public ApiResponse<OfficialResponse> createOfficial(@Valid @RequestBody CreateOfficialRequest request) {
        return ApiResponse.success(officialService.createOfficial(request), SuccessMessages.CREATED);
    }

    @GetMapping(ApiPaths.OFFICIAL_BY_ID)
    public ApiResponse<OfficialResponse> getOfficialById(@PathVariable Long id) {
        return ApiResponse.success(officialService.getOfficialById(id));
    }

    @GetMapping
    public ApiResponse<Page<OfficialResponse>> getAllOfficials(Pageable pageable) {
        return ApiResponse.success(officialService.getAllOfficials(pageable));
    }

    @PutMapping(ApiPaths.OFFICIAL_BY_ID)
    public ApiResponse<OfficialResponse> updateOfficial(@PathVariable Long id, @Valid @RequestBody UpdateOfficialRequest request) {
        return ApiResponse.success(officialService.updateOfficial(id, request), SuccessMessages.UPDATED);
    }

    @PatchMapping(ApiPaths.OFFICIAL_ACTIVATE)
    public ApiResponse<Void> activateOfficial(@PathVariable Long id) {
        officialService.activateOfficial(id);
        return ApiResponse.success(null, SuccessMessages.ACTIVATED);
    }

    @PatchMapping(ApiPaths.OFFICIAL_DEACTIVATE)
    public ApiResponse<Void> deactivateOfficial(@PathVariable Long id) {
        officialService.deactivateOfficial(id);
        return ApiResponse.success(null, SuccessMessages.DEACTIVATED);
    }
}