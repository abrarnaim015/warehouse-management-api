package com.example.warehouse.mapper;

import com.example.warehouse.dto.ItemRequest;
import com.example.warehouse.dto.ItemResponse;
import com.example.warehouse.entity.Item;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    Item toEntity(ItemRequest request);

    ItemResponse toResponse(Item item);

    void updateEntity(ItemRequest request, @MappingTarget Item item);
}

