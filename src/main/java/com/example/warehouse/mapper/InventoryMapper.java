package com.example.warehouse.mapper;

import com.example.warehouse.dto.InventoryResponse;
import com.example.warehouse.entity.Inventory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InventoryMapper {

    @Mapping(target = "variantId", source = "variant.id")
    InventoryResponse toResponse(Inventory inventory);
}

