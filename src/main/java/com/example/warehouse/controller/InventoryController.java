package com.example.warehouse.controller;

import com.example.warehouse.dto.InventoryResponse;
import com.example.warehouse.dto.InventoryUpdateRequest;
import com.example.warehouse.service.InventoryService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory")
@AllArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping("/{variantId}")
    public InventoryResponse getByVariantId(@PathVariable Long variantId) {
        return inventoryService.getByVariantId(variantId);
    }

    @PutMapping("/{variantId}")
    public InventoryResponse updateStock(
            @PathVariable Long variantId,
            @Valid @RequestBody InventoryUpdateRequest request
    ) {
        return inventoryService.updateStock(variantId, request);
    }
}
