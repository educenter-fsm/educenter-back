package com.educenter.educenterback.controller;
import com.mosofty.rh.dto.request.ResourceRequestDto;
import com.mosofty.rh.model.Resource;
import com.mosofty.rh.service.ResourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/resources")
public class ResourceController {

    private final ResourceService resourceService;

    @GetMapping
    public ResponseEntity<List<Resource>> getAllResources() {
        List<Resource> resources = resourceService.getAllResources();
        return new ResponseEntity<>(resources, HttpStatus.OK);
    }
    @GetMapping("with-pagination")
    public ResponseEntity<Page<Resource>> getAllResourcesWithPagination(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "5") int size) {
        Page<Resource> resources = resourceService.getAllResourcesWithPagination(page, size);
        return new ResponseEntity<>(resources, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resource> getResourceById(@PathVariable Long id) {
        Resource resource = resourceService.getResourceById(id);
        return new ResponseEntity<>(resource, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Resource> createResource(@RequestBody ResourceRequestDto resourceDto) {
        Resource savedResource = resourceService.saveResource(resourceDto);
        return new ResponseEntity<>(savedResource, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Resource> updateResource(@PathVariable Long id, @RequestBody ResourceRequestDto resourceDto) {
        Resource updatedResource = resourceService.updateResource(id, resourceDto);
        return new ResponseEntity<>(updatedResource, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResource(@PathVariable Long id) {
        resourceService.disableResource(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
