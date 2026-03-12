package com.example.warehouse.mapper;

import com.example.warehouse.dto.VariantRequest;
import com.example.warehouse.dto.VariantResponse;
import com.example.warehouse.entity.Variant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface VariantMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "item", ignore = true)
    @Mapping(target = "inventory", ignore = true)
    Variant toEntity(VariantRequest request);

    @Mapping(target = "itemId", source = "item.id")
    VariantResponse toResponse(Variant variant);

    @Mapping(target = "item", ignore = true)
    @Mapping(target = "inventory", ignore = true)
    void updateEntity(VariantRequest request, @MappingTarget Variant variant);
}

