package com.example.warehouse.service.impl;

import com.example.warehouse.dto.InventoryResponse;
import com.example.warehouse.dto.InventoryUpdateRequest;
import com.example.warehouse.entity.Inventory;
import com.example.warehouse.exception.VariantNotFoundException;
import com.example.warehouse.mapper.InventoryMapper;
import com.example.warehouse.repository.InventoryRepository;
import com.example.warehouse.service.InventoryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final InventoryMapper inventoryMapper;

    @Override
    @Transactional(readOnly = true)
    public InventoryResponse getByVariantId(Long variantId) {
        return inventoryMapper.toResponse(getInventoryEntityByVariantId(variantId));
    }

    @Override
    @Transactional
    public InventoryResponse updateStock(Long variantId, InventoryUpdateRequest request) {
        Inventory inventory = getInventoryEntityByVariantId(variantId);
        inventory.setStockQuantity(request.getStockQuantity());
        return inventoryMapper.toResponse(inventoryRepository.save(inventory));
    }

    private Inventory getInventoryEntityByVariantId(Long variantId) {
        return inventoryRepository.findByVariantId(variantId)
                .orElseThrow(() -> new VariantNotFoundException("Inventory not found for variant: " + variantId));
    }
}
