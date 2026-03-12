package com.example.warehouse.controller;

import com.example.warehouse.dto.VariantRequest;
import com.example.warehouse.dto.VariantResponse;
import com.example.warehouse.service.VariantService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/variants")
@AllArgsConstructor
public class VariantController {

    private final VariantService variantService;

    @PostMapping
    public ResponseEntity<VariantResponse> create(@Valid @RequestBody VariantRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(variantService.create(request));
    }

    @GetMapping
    public List<VariantResponse> getAll() {
        return variantService.getAll();
    }

    @GetMapping("/{id}")
    public VariantResponse getById(@PathVariable Long id) {
        return variantService.getById(id);
    }

    @PutMapping("/{id}")
    public VariantResponse update(@PathVariable Long id, @Valid @RequestBody VariantRequest request) {
        return variantService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        variantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
