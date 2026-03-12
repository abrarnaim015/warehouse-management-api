package com.example.warehouse.mapper;

import com.example.warehouse.dto.OrderItemResponse;
import com.example.warehouse.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    @Mapping(target = "variantId", source = "variant.id")
    OrderItemResponse toResponse(OrderItem orderItem);
}

