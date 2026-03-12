package com.example.warehouse.service;

import com.example.warehouse.dto.VariantRequest;
import com.example.warehouse.dto.VariantResponse;

import java.util.List;

public interface VariantService {

    VariantResponse create(VariantRequest request);

    List<VariantResponse> getAll();

    VariantResponse getById(Long id);

    VariantResponse update(Long id, VariantRequest request);

    void delete(Long id);
}

