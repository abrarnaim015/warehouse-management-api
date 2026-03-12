package com.example.warehouse.service.impl;

import com.example.warehouse.dto.VariantRequest;
import com.example.warehouse.dto.VariantResponse;
import com.example.warehouse.entity.Inventory;
import com.example.warehouse.entity.Item;
import com.example.warehouse.entity.Variant;
import com.example.warehouse.exception.ItemNotFoundException;
import com.example.warehouse.exception.VariantNotFoundException;
import com.example.warehouse.mapper.VariantMapper;
import com.example.warehouse.repository.InventoryRepository;
import com.example.warehouse.repository.ItemRepository;
import com.example.warehouse.repository.VariantRepository;
import com.example.warehouse.service.VariantService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class VariantServiceImpl implements VariantService {

    private final VariantRepository variantRepository;
    private final ItemRepository itemRepository;
    private final InventoryRepository inventoryRepository;
    private final VariantMapper variantMapper;

    @Override
    @Transactional
    public VariantResponse create(VariantRequest request) {
        Item item = itemRepository.findById(request.getItemId())
                .orElseThrow(() -> new ItemNotFoundException("Item not found: " + request.getItemId()));

        Variant variant = variantMapper.toEntity(request);
        variant.setItem(item);
        Variant savedVariant = variantRepository.save(variant);

        Inventory inventory = Inventory.builder()
                .variant(savedVariant)
                .stockQuantity(0)
                .build();
        inventoryRepository.save(inventory);
        savedVariant.setInventory(inventory);

        return variantMapper.toResponse(savedVariant);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VariantResponse> getAll() {
        return variantRepository.findAll().stream().map(variantMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public VariantResponse getById(Long id) {
        return variantMapper.toResponse(getVariantEntity(id));
    }

    @Override
    @Transactional
    public VariantResponse update(Long id, VariantRequest request) {
        Variant variant = getVariantEntity(id);
        Item item = itemRepository.findById(request.getItemId())
                .orElseThrow(() -> new ItemNotFoundException("Item not found: " + request.getItemId()));

        variantMapper.updateEntity(request, variant);
        variant.setItem(item);
        return variantMapper.toResponse(variantRepository.save(variant));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Variant variant = getVariantEntity(id);
        inventoryRepository.findByVariantId(id).ifPresent(inventoryRepository::delete);
        variantRepository.delete(variant);
    }

    private Variant getVariantEntity(Long id) {
        return variantRepository.findById(id)
                .orElseThrow(() -> new VariantNotFoundException("Variant not found: " + id));
    }
}
