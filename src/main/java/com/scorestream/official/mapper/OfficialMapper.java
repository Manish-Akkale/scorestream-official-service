package com.scorestream.official.mapper;

import com.scorestream.official.config.MapperConfiguration;
import com.scorestream.official.dto.request.CreateOfficialRequest;
import com.scorestream.official.dto.request.UpdateOfficialRequest;
import com.scorestream.official.dto.response.OfficialResponse;
import com.scorestream.official.entity.Official;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(config = MapperConfiguration.class)
public interface OfficialMapper {

    Official toEntity(CreateOfficialRequest request);

    OfficialResponse toResponse(Official official);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(UpdateOfficialRequest request, @MappingTarget Official official);
}