package com.educenter.educenterback.mapper;

import com.mosofty.rh.dto.request.ResourceRequestDto;
import com.mosofty.rh.model.Resource;
import com.mosofty.rh.repository.StatusRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ResourceMapper {

    private final ModelMapper modelMapper;
    private final StatusRepository statusRepository;

    public ResourceRequestDto toDto(Resource resource) {
        return modelMapper.map(resource, ResourceRequestDto.class);
    }

    public Resource toEntity(ResourceRequestDto resourceDto) {
        return modelMapper.map(resourceDto, Resource.class);
    }
}

