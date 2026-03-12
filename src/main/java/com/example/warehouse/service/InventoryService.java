package com.example.warehouse.service;

import com.example.warehouse.dto.InventoryResponse;
import com.example.warehouse.dto.InventoryUpdateRequest;

public interface InventoryService {

    InventoryResponse getByVariantId(Long variantId);

    InventoryResponse updateStock(Long variantId, InventoryUpdateRequest request);
}

