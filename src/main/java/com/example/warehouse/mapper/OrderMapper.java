package com.example.warehouse.mapper;

import com.example.warehouse.dto.OrderResponse;
import com.example.warehouse.entity.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = OrderItemMapper.class)
public interface OrderMapper {

    OrderResponse toResponse(Order order);
}

