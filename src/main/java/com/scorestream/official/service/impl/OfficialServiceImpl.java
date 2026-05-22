package com.scorestream.official.service.impl;

import com.scorestream.official.dto.request.CreateOfficialRequest;
import com.scorestream.official.dto.request.UpdateOfficialRequest;
import com.scorestream.official.dto.response.OfficialResponse;
import com.scorestream.official.entity.Official;
import com.scorestream.official.exception.ExceptionFactory;
import com.scorestream.official.mapper.OfficialMapper;
import com.scorestream.official.repository.OfficialRepository;
import com.scorestream.official.service.OfficialService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OfficialServiceImpl implements OfficialService {

    private final OfficialRepository officialRepository;
    private final OfficialMapper officialMapper;

    @Override
    @Transactional
    public OfficialResponse createOfficial(CreateOfficialRequest request) {
        Official official = officialMapper.toEntity(request);
        Official savedOfficial = officialRepository.save(official);
        return officialMapper.toResponse(savedOfficial);
    }

    @Override
    public OfficialResponse getOfficialById(Long id) {
        Official official = findOfficialById(id);
        return officialMapper.toResponse(official);
    }

    @Override
    public Page<OfficialResponse> getAllOfficials(Pageable pageable) {
        return officialRepository.findAll(pageable)
                .map(officialMapper::toResponse);
    }

    @Override
    @Transactional
    public OfficialResponse updateOfficial(Long id, UpdateOfficialRequest request) {
        Official official = findOfficialById(id);
        officialMapper.updateEntity(request, official);
        Official updatedOfficial = officialRepository.save(official);
        return officialMapper.toResponse(updatedOfficial);
    }

    @Override
    @Transactional
    public void activateOfficial(Long id) {
        Official official = findOfficialById(id);
        official.activate();
        officialRepository.save(official);
    }

    @Override
    @Transactional
    public void deactivateOfficial(Long id) {
        Official official = findOfficialById(id);
        official.deactivate();
        officialRepository.save(official);
    }

    private Official findOfficialById(Long id) {
        return officialRepository.findById(id)
                .orElseThrow(ExceptionFactory::officialNotFound);
    }
}