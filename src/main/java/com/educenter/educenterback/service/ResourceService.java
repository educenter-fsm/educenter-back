package com.educenter.educenterback.service;
import com.mosofty.rh.dto.request.ResourceRequestDto;
import com.mosofty.rh.exception.ResourceAlreadyExistsException;
import com.mosofty.rh.exception.ResourceNotFoundException;
import com.mosofty.rh.mapper.ResourceMapper;
import com.mosofty.rh.model.Resource;
import com.mosofty.rh.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResourceService {

    private final ResourceRepository resourceRepository;
    private final ResourceMapper resourceMapper;

    public List<Resource> getAllResources() {
        return resourceRepository.findAll();
    }
    public Page<Resource> getAllResourcesWithPagination(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        return resourceRepository.findAll(pageRequest);
    }
    public Resource getResourceById(Long id) {
        return resourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource with id " + id + " not found"));
    }

    public Resource saveResource(ResourceRequestDto resourceDto) {
        Resource resource = resourceMapper.toEntity(resourceDto);
        return resourceRepository.save(resource);
    }

    public Resource updateResource(Long id, ResourceRequestDto resourceDto) {
        if (!resourceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Resource with id : " + id + " not found");
        }
        Resource resource = resourceMapper.toEntity(resourceDto);
        resource.setId(id);
        return resourceRepository.save(resource);
    }

    public void disableResource(Long id) {
        Resource resource = getResourceById(id);
        resource.setEnabled(false);
        resourceRepository.save(resource);
    }


}
